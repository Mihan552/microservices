package com.ssau.companyservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "company", schema = "company-schema")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String ogrn;
    private String activityDescription;
    private Long chiefId;

    public Company() {}

    public Company(Long id, String name, String ogrn, String activityDescription, Long chiefId) {
        this.id = id;
        this.name = name;
        this.ogrn = ogrn;
        this.activityDescription = activityDescription;
        this.chiefId = chiefId;
    }

    // геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOgrn() { return ogrn; }
    public void setOgrn(String ogrn) { this.ogrn = ogrn; }

    public String getActivityDescription() { return activityDescription; }
    public void setActivityDescription(String activityDescription) { this.activityDescription = activityDescription; }

    public Long getChiefId() { return chiefId; }
    public void setChiefId(Long chiefId) { this.chiefId = chiefId; }
}