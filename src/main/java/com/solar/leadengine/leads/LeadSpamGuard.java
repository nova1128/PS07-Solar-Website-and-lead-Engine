package com.solar.leadengine.leads;

import org.springframework.stereotype.Component;

/** Rejects submissions that fill the hidden honeypot field. */
@Component
public class LeadSpamGuard {
    public void verify(LeadRequest request) {
        if (request.getWebsite() != null && !request.getWebsite().isBlank()) {
            throw new IllegalArgumentException("Spam submission rejected");
        }
    }
}
