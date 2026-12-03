package com.solar.leadengine.leads;

import com.solar.leadengine.domain.PipelineStage;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sales")
public class SalesController {
    private final LeadService service;

    public SalesController(LeadService service) {
        this.service = service;
    }

    @GetMapping("/leads")
    public String leads(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("leads", service.search(q));
        model.addAttribute("stages", PipelineStage.values());
        model.addAttribute("q", q == null ? "" : q);
        return "sales/leads";
    }

    @PostMapping("/leads/{id}/stage")
    public String stage(@PathVariable Long id, @RequestParam PipelineStage stage) {
        service.changeStage(id, stage);
        return "redirect:/sales/leads";
    }
}
