package com.solar.leadengine.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PublicPageController {
    @GetMapping("/") public String home() { return "index"; }
    @GetMapping("/services") public String services() { return "services"; }
    @GetMapping("/projects") public String projects() { return "projects"; }
}
