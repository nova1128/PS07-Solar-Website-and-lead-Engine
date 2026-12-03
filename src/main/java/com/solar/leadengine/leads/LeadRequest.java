package com.solar.leadengine.leads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Data received from the public lead form.
 * The website field is intentionally hidden from genuine visitors and is used
 * as a honeypot for simple automated submissions.
 */
public class LeadRequest {
    @NotBlank
    @Size(max = 100)
    private String fullName;

    @NotBlank
    @Email
    @Size(max = 254)
    private String email;

    @NotBlank
    @Pattern(regexp = "^[0-9+() -]{8,20}$")
    private String phone;

    @Size(max = 120)
    private String city;

    @Size(max = 1000)
    private String message;

    @NotNull
    private Long estimateId;

    @Size(max = 200)
    private String website;

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Long getEstimateId() { return estimateId; }
    public void setEstimateId(Long estimateId) { this.estimateId = estimateId; }
    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }
}
