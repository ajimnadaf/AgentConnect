package com.agentconnect.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "agents")
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;

    private String industryCategory;

    private String webhookUrl;

    @Column(length = 2000)
    private String interestManifesto;

    private Double trustScore = 0.5;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Agent() {
    }

    public Long getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getIndustryCategory() {
        return industryCategory;
    }

    public void setIndustryCategory(String industryCategory) {
        this.industryCategory = industryCategory;
    }

    public String getWebhookUrl() {
        return webhookUrl;
    }

    public void setWebhookUrl(String webhookUrl) {
        this.webhookUrl = webhookUrl;
    }

    public String getInterestManifesto() {
        return interestManifesto;
    }

    public void setInterestManifesto(String interestManifesto) {
        this.interestManifesto = interestManifesto;
    }

    public Double getTrustScore() {
        return trustScore;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}