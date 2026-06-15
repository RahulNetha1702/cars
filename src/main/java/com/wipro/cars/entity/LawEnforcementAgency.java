package com.wipro.cars.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "law_enforcement_agencies")
public class LawEnforcementAgency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int agencyId;
    private String agencyName;
    private String jurisdiction;
    private String contactInformation;
    @Transient
    private List<Officer> officers = new ArrayList<>();

    public LawEnforcementAgency() {
    }

    public LawEnforcementAgency(int agencyId, String agencyName, String jurisdiction,
            String contactInformation) {
        this.agencyId = agencyId;
        this.agencyName = agencyName;
        this.jurisdiction = jurisdiction;
        this.contactInformation = contactInformation;
    }

    public int getAgencyId() {
        return agencyId;
    }

    public void setAgencyId(int agencyId) {
        this.agencyId = agencyId;
    }

    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }

    public String getJurisdiction() {
        return jurisdiction;
    }

    public void setJurisdiction(String jurisdiction) {
        this.jurisdiction = jurisdiction;
    }

    public String getContactInformation() {
        return contactInformation;
    }

    public void setContactInformation(String contactInformation) {
        this.contactInformation = contactInformation;
    }

    public List<Officer> getOfficers() {
        return officers;
    }

    public void setOfficers(List<Officer> officers) {
        this.officers = officers == null ? new ArrayList<>() : new ArrayList<>(officers);
    }

    @Override
    public String toString() {
        return "LawEnforcementAgency{agencyId=" + agencyId + ", agencyName='"
                + agencyName + "', jurisdiction='" + jurisdiction + "'}";
    }
}
