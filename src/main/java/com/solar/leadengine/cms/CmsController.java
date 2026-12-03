package com.solar.leadengine.cms;

import com.solar.leadengine.domain.ContentPage;
import com.solar.leadengine.repository.ContentPageRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@Controller
public class CmsController {
    private final ContentPageRepository pages;
    public CmsController(ContentPageRepository pages){this.pages=pages;}

    @GetMapping("/content/{slug}") public String page(@PathVariable String slug, Model model){
        ContentPage page=pages.findBySlugAndPublishedTrue(slug).orElseThrow();
        model.addAttribute("page",page); return "content/page";
    }
    @GetMapping("/admin/pages") public String list(Model model){model.addAttribute("pages",pages.findAll());return "admin/pages";}
    @GetMapping("/admin/pages/new") public String form(Model model){model.addAttribute("page",new ContentPage());return "admin/page-form";}
    @PostMapping("/admin/pages") public String save(@ModelAttribute ContentPage page){
        page.setUpdatedAt(LocalDateTime.now()); pages.save(page); return "redirect:/admin/pages";
    }
}