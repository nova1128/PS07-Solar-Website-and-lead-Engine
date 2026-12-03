(() => {
  const mapElement = document.getElementById('map');
  if (!mapElement || !window.L) return;

  const map = L.map(mapElement).setView([27.1767, 78.0081], 18);
  L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
    maxZoom: 22, attribution: '&copy; OpenStreetMap contributors'
  }).addTo(map);

  const drawnItems = new L.FeatureGroup();
  map.addLayer(drawnItems);
  map.addControl(new L.Control.Draw({
    draw: { polygon: { allowIntersection: false, showArea: true }, rectangle: true,
      circle: false, marker: false, polyline: false, circlemarker: false },
    edit: { featureGroup: drawnItems, remove: true }
  }));

  let currentEstimate = null;
  const estimateButton = document.getElementById('estimateBtn');
  const estimateStatus = document.getElementById('estimateStatus');
  const result = document.getElementById('result');
  const leadForm = document.getElementById('leadForm');
  const leadStatus = document.getElementById('leadStatus');

  function polygonAreaSqM(layer) {
    const rings = layer.getLatLngs();
    const points = Array.isArray(rings[0]) ? rings[0] : rings;
    const radians = points.map(point => [point.lat * Math.PI / 180, point.lng * Math.PI / 180]);
    const earthRadius = 6378137;
    let sum = 0;
    for (let i = 0; i < radians.length; i++) {
      const current = radians[i];
      const next = radians[(i + 1) % radians.length];
      sum += (next[1] - current[1]) * (2 + Math.sin(current[0]) + Math.sin(next[0]));
    }
    return Math.abs(sum * earthRadius * earthRadius / 2);
  }

  function activeRoofLayer() { return drawnItems.getLayers()[0] || null; }
  map.on(L.Draw.Event.CREATED, event => {
    drawnItems.clearLayers(); drawnItems.addLayer(event.layer);
    currentEstimate = null; result.hidden = true; estimateStatus.textContent = 'Roof boundary added. Calculate to see your estimate.';
  });
  map.on(L.Draw.Event.EDITED, () => { currentEstimate = null; result.hidden = true; estimateStatus.textContent = 'Roof boundary updated. Recalculate your estimate.'; });
  map.on(L.Draw.Event.DELETED, () => { currentEstimate = null; result.hidden = true; estimateStatus.textContent = 'Roof boundary removed.'; });

  estimateButton.addEventListener('click', async () => {
    const layer = activeRoofLayer();
    if (!layer) { estimateStatus.textContent = 'Draw your roof boundary first.'; return; }
    const area = polygonAreaSqM(layer);
    if (!Number.isFinite(area) || area < 1) { estimateStatus.textContent = 'Please draw a larger, valid roof boundary.'; return; }
    estimateButton.disabled = true; estimateStatus.textContent = 'Calculating your estimate…';
    try {
      const response = await fetch('/api/estimates', {
        method: 'POST', headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ roofAreaSqM: area, polygonJson: JSON.stringify(layer.toGeoJSON().geometry) })
      });
      if (!response.ok) throw new Error('Estimate request failed');
      currentEstimate = await response.json();
      result.replaceChildren();
      const heading = document.createElement('h3'); heading.textContent = 'Your indicative estimate'; result.appendChild(heading);
      const values = [
        ['Roof area', `${currentEstimate.roofAreaSqM.toFixed(1)} m²`],
        ['Usable roof area', `${Number(currentEstimate.usableAreaSqM || currentEstimate.roofAreaSqM * 0.8).toFixed(1)} m²`],
        ['Solar system', `${currentEstimate.systemSizeKw.toFixed(2)} kW · ${currentEstimate.panelCount} panels`],
        ['Monthly generation', `${currentEstimate.monthlyGenerationKwh.toFixed(0)} kWh`],
        ['Estimated installation cost', `₹${currentEstimate.estimatedCost.toLocaleString('en-IN', { maximumFractionDigits: 0 })}`],
        ['Estimated monthly savings', `₹${currentEstimate.monthlySavings.toLocaleString('en-IN', { maximumFractionDigits: 0 })}`]
      ];
      values.forEach(([label, value]) => { const line = document.createElement('p'); const strong = document.createElement('strong'); strong.textContent = `${label}: `; line.append(strong, document.createTextNode(value)); result.appendChild(line); });
      result.hidden = false; estimateStatus.textContent = 'Estimate saved. You can now request a callback.';
    } catch (error) { estimateStatus.textContent = 'Could not calculate the estimate. Please try again.'; }
    finally { estimateButton.disabled = false; }
  });

  leadForm.addEventListener('submit', async event => {
    event.preventDefault();
    if (!currentEstimate || !currentEstimate.id) { leadStatus.textContent = 'Calculate an estimate before requesting a callback.'; return; }
    const data = Object.fromEntries(new FormData(leadForm).entries());
    data.estimateId = currentEstimate.id;
    try {
      const response = await fetch('/api/leads', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(data) });
      if (!response.ok) throw new Error('Lead submission failed');
      leadStatus.textContent = 'Thank you. Your callback request has been submitted.'; leadForm.reset();
    } catch (error) { leadStatus.textContent = 'Submission failed. Please check your details and try again.'; }
  });
})();
