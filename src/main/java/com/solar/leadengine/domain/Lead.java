package com.solar.leadengine.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(indexes = {@Index(name="idx_lead_email", columnList="email"), @Index(name="idx_lead_stage", columnList="stage")})
public class Lead {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @jakarta.validation.constraints.NotBlank private String fullName;
    @jakarta.validation.constraints.Email @jakarta.validation.constraints.NotBlank private String email;
    @jakarta.validation.constraints.NotBlank private String phone;
    private String city;
    private String message;
    @ManyToOne(fetch=FetchType.LAZY) private RoofEstimate estimate;
    @Enumerated(EnumType.STRING) private PipelineStage stage = PipelineStage.NEW;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId(){return id;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;}
    public void setPhone(String v){phone=v;} public String getCity(){return city;} public void setCity(String v){city=v;}
    public String getMessage(){return message;} public void setMessage(String v){message=v;}
    public RoofEstimate getEstimate(){return estimate;} public void setEstimate(RoofEstimate v){estimate=v;}
    public PipelineStage getStage(){return stage;} public void setStage(PipelineStage v){stage=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
