package com.solar.leadengine.estimate;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EstimatePageController {
    @GetMapping("/estimate")
    public String estimatePage() { return "estimate"; }
}
