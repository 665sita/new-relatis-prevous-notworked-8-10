package com.relatis.admin.application.adapter;

import java.util.Optional;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.relatis.admin.domain.model.ApiResponse;
import com.relatis.admin.domain.model.CrmConfiguration;
import com.relatis.admin.domain.service.CrmConfigurationService;

@RestController
@RequestMapping("/api/crm-configurations")
@CrossOrigin
public class CrmConfigurationController {

    private final CrmConfigurationService crmConfigurationService;

    public CrmConfigurationController(CrmConfigurationService crmConfigurationService) {
        this.crmConfigurationService = crmConfigurationService;
    }

    @PostMapping("/save")
    public ResponseEntity<ApiResponse<CrmConfiguration>> save(@RequestBody CrmConfiguration request, HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        CrmConfiguration saved = crmConfigurationService.save(request);
        return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, saved));
    }

    @PostMapping("/update")
    public ResponseEntity<ApiResponse<CrmConfiguration>> update(@RequestBody CrmConfiguration request, HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        CrmConfiguration saved = crmConfigurationService.save(request);
        return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, saved));
    }

    @PostMapping("/get")
    public ResponseEntity<ApiResponse<CrmConfiguration>> getByOrganization(@RequestBody CrmConfiguration request, HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        Integer orgId = request != null ? request.getOrgId() : null;
        Optional<CrmConfiguration> config = orgId == null ? Optional.empty() : crmConfigurationService.getByOrgId(orgId);
        return config
                .map(value -> ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, value)))
                .orElseGet(() -> ResponseEntity.status(404).body(ApiResponse.ofFailure(404, ref, "Not Found")));
    }
}
