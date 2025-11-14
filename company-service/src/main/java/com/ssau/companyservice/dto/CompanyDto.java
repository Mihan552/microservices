package com.ssau.companyservice.dto;

import com.ssau.companyservice.entity.Company;

public class CompanyDto {
    private Long id;
    private String name;
    private String ogrn;
    private String activityDescription;
    private String chiefName;
    private Long chiefId;

    public CompanyDto() {}

    public CompanyDto(Long id, String name, String ogrn, String activityDescription, Long chiefId) {
        this.id = id;
        this.name = name;
        this.ogrn = ogrn;
        this.activityDescription = activityDescription;
        this.chiefId = chiefId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getOgrn() { return ogrn; }
    public void setOgrn(String ogrn) { this.ogrn = ogrn; }

    public String getActivityDescription() { return activityDescription; }
    public void setActivityDescription(String activityDescription) { this.activityDescription = activityDescription; }

    public String getChiefName() { return chiefName; }
    public void setChiefName(String chiefName) { this.chiefName = chiefName; }

    public Long getChiefId() { return chiefId; }
    public void setChiefId(Long chiefId) { this.chiefId = chiefId; }

    public static Company toEntity(CompanyDto dto) {
        return new Company(dto.getId(), dto.getName(), dto.getOgrn(), dto.getActivityDescription(), dto.getChiefId());
    }

    public static CompanyDto toDto(Company company) {
        CompanyDto dto = new CompanyDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setOgrn(company.getOgrn());
        dto.setActivityDescription(company.getActivityDescription());
        dto.setChiefId(company.getChiefId());
        return dto;
    }
}