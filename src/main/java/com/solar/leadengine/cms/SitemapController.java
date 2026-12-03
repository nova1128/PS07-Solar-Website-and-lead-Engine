package com.solar.leadengine.cms;
import com.solar.leadengine.repository.ContentPageRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
@RestController
public class SitemapController {
    private final ContentPageRepository pages;
    @Value("${app.base-url:http://localhost:8080}") private String baseUrl;
    public SitemapController(ContentPageRepository pages){this.pages=pages;}
    @GetMapping(value="/sitemap.xml", produces=MediaType.APPLICATION_XML_VALUE)
    public String sitemap(){
        StringBuilder xml=new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?><urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">");
        for(String path:new String[]{"/","/services","/projects","/estimate"}) xml.append("<url><loc>").append(baseUrl).append(path).append("</loc></url>");
        pages.findByPublishedTrue().forEach(p->xml.append("<url><loc>").append(baseUrl).append("/content/").append(p.getSlug()).append("</loc><lastmod>").append(LocalDate.now()).append("</lastmod></url>"));
        return xml.append("</urlset>").toString();
    }
}