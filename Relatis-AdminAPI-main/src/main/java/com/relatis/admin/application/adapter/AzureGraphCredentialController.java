package com.relatis.admin.application.adapter;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.relatis.admin.domain.model.ApiResponse;
import com.relatis.admin.domain.model.AzureGraphCredential;
import com.relatis.admin.domain.model.AzureGraphCredentialRequest;
import com.relatis.admin.domain.model.AzureGraphCredentialResponse;
import com.relatis.admin.domain.model.AzureGraphCredentialUpdateRequest;
import com.relatis.admin.domain.model.IdRequest;
import com.relatis.admin.domain.service.AzureGraphCredentialService;

@RestController
@RequestMapping("/api/azure-creds")
@CrossOrigin
public class AzureGraphCredentialController {

    private static final Logger logger = LoggerFactory.getLogger(AzureGraphCredentialController.class);

    private final AzureGraphCredentialService service;

    public AzureGraphCredentialController(AzureGraphCredentialService service) {
        this.service = service;
    }

    @PostMapping("/list")
    public ResponseEntity<ApiResponse<List<AzureGraphCredentialResponse>>> list(
            @RequestBody(required = false) AzureGraphCredentialRequest req,
            HttpServletRequest request) {
        String ref = request.getRequestURI();
        Integer orgId = req != null ? req.getOrgId() : null;
        List<AzureGraphCredentialResponse> list = service.findByOrgId(orgId)
                .stream().map(this::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, list));
    }

    @PostMapping("/get")
    public ResponseEntity<ApiResponse<AzureGraphCredentialResponse>> get(@RequestBody IdRequest req, HttpServletRequest request) {
        String ref = request.getRequestURI();
        return service.findById(req.getId())
                .map(entity -> ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, toResponse(entity))))
                .orElseGet(() -> ResponseEntity.status(501).body(ApiResponse.ofFailure(501, ref, "Not Found")));
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<AzureGraphCredentialResponse>> create(@RequestBody AzureGraphCredentialRequest req, HttpServletRequest request) {
        String ref = request.getRequestURI();
        AzureGraphCredential saved = service.save(toEntity(req));
        AzureGraphCredentialResponse resp = toResponse(saved);
        resp.setMessage("Successfully created");
        return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, resp));
    }

    @PostMapping("/update")
    public ResponseEntity<ApiResponse<AzureGraphCredentialResponse>> update(@RequestBody AzureGraphCredentialUpdateRequest req, HttpServletRequest request) {
        String ref = request.getRequestURI();
        return service.findById(req.getId()).map(existing -> {
            existing.setClientId(req.getClientId());
            existing.setClientSecret(req.getClientSecret());
            existing.setEmail(req.getEmail());
            existing.setRefreshToken(req.getRefreshToken());
            existing.setType(req.getType());
            existing.setFilterEmail(req.getFilterEmail());
            AzureGraphCredential saved = service.save(existing);
            AzureGraphCredentialResponse resp = toResponse(saved);
            resp.setMessage("Successfully updated");
            return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, resp));
        }).orElseGet(() -> ResponseEntity.status(501).body(ApiResponse.ofFailure(501, ref, "Not Found")));
    }

    private AzureGraphCredential toEntity(AzureGraphCredentialRequest req) {
        AzureGraphCredential entity = new AzureGraphCredential();
        entity.setTenantId(req.getTenantId());
        entity.setClientId(req.getClientId());
        entity.setClientSecret(req.getClientSecret());
        entity.setCertificatePath(req.getCertificatePath());
        entity.setCertificatePassword(req.getCertificatePassword());
        entity.setAuthType(req.getAuthType());
        entity.setEmail(req.getEmail());
        entity.setOrgId(req.getOrgId());
        entity.setRefreshToken(req.getRefreshToken());
        entity.setType(req.getType());
        entity.setFilterEmail(req.getFilterEmail());
        return entity;
    }

    private AzureGraphCredentialResponse toResponse(AzureGraphCredential entity) {
        AzureGraphCredentialResponse response = new AzureGraphCredentialResponse();
        response.setId(entity.getId());
        response.setTenantId(entity.getTenantId());
        response.setClientId(entity.getClientId());
        response.setCertificatePath(entity.getCertificatePath());
        response.setCertificatePassword(entity.getCertificatePassword());
        response.setAuthType(entity.getAuthType());
        response.setEmail(entity.getEmail());
        response.setOrgId(entity.getOrgId());
        response.setType(entity.getType());
        response.setFilterEmail(entity.getFilterEmail());
        return response;
    }
}
