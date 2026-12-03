package com.solar.leadengine.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ContentPage {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(unique=true, nullable=false) private String slug;
    private String title;
    @Lob private String body;
    private boolean published = false;
    private LocalDateTime updatedAt = LocalDateTime.now();
    public Long getId(){return id;} public String getSlug(){return slug;} public void setSlug(String v){slug=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getBody(){return body;}
    public void setBody(String v){body=v;} public boolean isPublished(){return published;} public void setPublished(boolean v){published=v;}
    public LocalDateTime getUpdatedAt(){return updatedAt;} public void setUpdatedAt(LocalDateTime v){updatedAt=v;}
}
