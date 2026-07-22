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
import com.relatis.admin.domain.model.WhatsappConfiguration;
import com.relatis.admin.domain.service.WhatsappConfigurationService;

@RestController
@RequestMapping("/api/whatsapp-configurations")
@CrossOrigin
public class WhatsappConfigurationController {

    private final WhatsappConfigurationService whatsappConfigurationService;

    public WhatsappConfigurationController(WhatsappConfigurationService whatsappConfigurationService) {
        this.whatsappConfigurationService = whatsappConfigurationService;
    }

    @PostMapping("/save")
    public ResponseEntity<ApiResponse<WhatsappConfiguration>> save(@RequestBody WhatsappConfiguration request,
            HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        WhatsappConfiguration saved = whatsappConfigurationService.save(request);
        return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, saved));
    }

    @PostMapping("/update")
    public ResponseEntity<ApiResponse<WhatsappConfiguration>> update(@RequestBody WhatsappConfiguration request,
            HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        WhatsappConfiguration saved = whatsappConfigurationService.save(request);
        return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, saved));
    }

    @PostMapping("/get")
    public ResponseEntity<ApiResponse<WhatsappConfiguration>> getByOrganization(
            @RequestBody WhatsappConfiguration request, HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        Integer orgId = request != null ? request.getOrgId() : null;
        Optional<WhatsappConfiguration> config = orgId == null ? Optional.empty()
                : whatsappConfigurationService.getByOrgId(orgId);
        return config
                .map(value -> ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, value)))
                .orElseGet(() -> ResponseEntity.status(404).body(ApiResponse.ofFailure(404, ref, "Not Found")));
    }
}
