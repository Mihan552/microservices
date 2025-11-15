package com.ssau.userservice.service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "company-service", //← Имя сервиса в Eureka
        path = "/api/companies"  // ← Базовый путь API
)
public interface CompanyServiceFeignClient {
    @GetMapping("/exists-by-id/{companyId}")
    Boolean existById(@PathVariable("companyId") Long companyId);

    @GetMapping("/{companyId}/name")
    String getCompanyNameById(@PathVariable("companyId") Long companyId);
}
