# Solar Lead Engine

A Spring Boot application for a solar marketing website and rooftop solar estimator. Visitors can draw a roof boundary on a map and receive an indicative system-size, generation, installation-cost, and savings estimate.

## Features

- Public home, services, and projects pages
- Leaflet map with polygon and rectangle drawing/editing on the estimator page
- Roof estimate calculation saved to a local H2 database
- Thymeleaf templates and responsive site styles

## Requirements

- Java 17 or newer
- Maven

## Run locally

From the project root:

```shell
mvn spring-boot:run
```

The application starts at <http://localhost:8080>.

Run the test suite with:

```shell
mvn test
```

## Pages and API

| Method | Path | Purpose |
| --- | --- | --- |
| `GET` | `/` | Home page |
| `GET` | `/services` | Services page |
| `GET` | `/projects` | Projects page |
| `GET` | `/estimate` | Rooftop estimator and callback form |
| `POST` | `/api/estimates` | Validate and save an estimate |

The estimate endpoint accepts JSON containing a positive `roofAreaSqM` and a non-empty `polygonJson` string:

```json
{
  "roofAreaSqM": 120.0,
  "polygonJson": "{\"type\":\"Polygon\",\"coordinates\":[[[78.0,27.0],[78.001,27.0],[78.001,27.001],[78.0,27.001],[78.0,27.0]]]}"
}
```

The estimator page's callback form is wired to `POST /api/leads`, but this branch does not include that API endpoint. Callback submissions therefore require the lead API to be implemented or integrated before they can succeed.

## Configuration

The default database is file-backed H2 at `./data/solar`. The H2 console is enabled at `/h2-console`.

Estimate defaults are configured in `src/main/resources/application.properties`:

- `app.estimate.price-per-kw`: installation price per kW (default `65000`)
- `app.estimate.monthly-units-per-kw`: estimated monthly generation per kW (default `120`)
- `app.estimate.electricity-tariff`: savings tariff per kWh (default `8`, supplied by the service if unset)

The estimate is indicative only; a site survey is required for a final proposal.
