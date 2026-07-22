package com.relatis.admin.application.adapter;

import java.util.Optional;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.relatis.admin.domain.model.ApiResponse;
import com.relatis.admin.domain.model.OrganizationConfiguration;
import com.relatis.admin.domain.service.OrganizationConfigurationService;

@RestController
@RequestMapping("/api/organization-configurations")
@CrossOrigin
public class OrganizationConfigurationController {

    private final OrganizationConfigurationService organizationConfigurationService;

    public OrganizationConfigurationController(OrganizationConfigurationService organizationConfigurationService) {
        this.organizationConfigurationService = organizationConfigurationService;
    }

    @PostMapping("/save")
    public ResponseEntity<ApiResponse<OrganizationConfiguration>> save(@RequestBody OrganizationConfiguration request,
            HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        System.out.println("=== SAVE REQUEST ===");
        System.out.println("OrgId: " + request.getOrgId());
        System.out.println("Logo URL: " + request.getOrganizationLogoUrl());
        System.out.println("Config ID: " + request.getId());
        OrganizationConfiguration saved = organizationConfigurationService.save(request);
        System.out.println("=== SAVED CONFIG ===");
        System.out.println("Saved OrgId: " + saved.getOrgId());
        System.out.println("Saved Logo URL: " + saved.getOrganizationLogoUrl());
        System.out.println("Saved Config ID: " + saved.getId());
        return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, saved));
    }

    @PostMapping("/update")
    public ResponseEntity<ApiResponse<OrganizationConfiguration>> update(@RequestBody OrganizationConfiguration request,
            HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        System.out.println("=== UPDATE REQUEST ===");
        System.out.println("OrgId: " + request.getOrgId());
        System.out.println("Logo URL: " + request.getOrganizationLogoUrl());
        System.out.println("Config ID: " + request.getId());
        try {
            OrganizationConfiguration updated = organizationConfigurationService.update(request);
            System.out.println("=== UPDATED CONFIG ===");
            System.out.println("Updated OrgId: " + updated.getOrgId());
            System.out.println("Updated Logo URL: " + updated.getOrganizationLogoUrl());
            System.out.println("Updated Config ID: " + updated.getId());
            return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, updated));
        } catch (IllegalArgumentException e) {
            System.err.println("Update failed: " + e.getMessage());
            return ResponseEntity.status(404).body(ApiResponse.ofFailure(404, ref, e.getMessage()));
        }
    }

    @PostMapping("/get")
    public ResponseEntity<ApiResponse<OrganizationConfiguration>> getByOrganization(@RequestBody OrganizationConfiguration request,
            HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        Integer orgId = request != null ? request.getOrgId() : null;
        System.out.println("=== GET REQUEST ===");
        System.out.println("Requesting config for OrgId: " + orgId);
        Optional<OrganizationConfiguration> config = orgId == null ? Optional.empty()
                : organizationConfigurationService.getByOrgId(orgId);
        
        if (config.isPresent()) {
            System.out.println("=== FOUND CONFIG ===");
            System.out.println("Found OrgId: " + config.get().getOrgId());
            System.out.println("Found Logo URL: " + config.get().getOrganizationLogoUrl());
            System.out.println("Found Config ID: " + config.get().getId());
        } else {
            System.out.println("=== NO CONFIG FOUND ===");
            System.out.println("No config found for OrgId: " + orgId);
        }
        
        return config
                .map(value -> ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, value)))
                .orElseGet(() -> ResponseEntity.status(404).body(ApiResponse.ofFailure(404, ref, "Not Found")));
    }

    @PostMapping("/upload-logo")
    public ResponseEntity<ApiResponse<String>> uploadLogo(@RequestParam("file") MultipartFile file,
            @RequestParam(value = "orgId", required = false) Integer orgId,
            HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.ofFailure(400, ref, "Logo file is required."));
        }

        try {
            // Create uploads directory in the application's working directory (where JAR runs from)
            String uploadDir = "uploads/organization-logos";
            if (orgId != null && orgId > 0) {
                uploadDir = uploadDir + "/" + orgId;
            }
            
            Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(uploadPath);

            String extension = "";
            String originalFilename = file.getOriginalFilename();
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf('.'));
            }

            String filename = UUID.randomUUID().toString() + extension;
            Path targetPath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            // Return relative URL path that will be accessible
            String logoUrl = "/uploads/organization-logos/";
            if (orgId != null && orgId > 0) {
                logoUrl = logoUrl + orgId + "/";
            }
            logoUrl = logoUrl + filename;
            
            System.out.println("Logo uploaded successfully to: " + targetPath.toString());
            System.out.println("Logo URL: " + logoUrl);
            System.out.println("=== SENDING RESPONSE ===");
            System.out.println("Response format: ApiResponse.ofSuccess(200, ref, logoUrl)");
            System.out.println("Logo URL being returned: " + logoUrl);
            System.out.println("OrgId: " + orgId);
            
            return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, logoUrl));
        } catch (IOException e) {
            System.err.println("Logo upload failed: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(500).body(ApiResponse.ofFailure(500, ref, "Unable to save logo file: " + e.getMessage()));
        }
    }

    @PostMapping("/upload-logo/update")
    public ResponseEntity<ApiResponse<OrganizationConfiguration>> uploadLogoAndUpdate(
            @RequestParam("file") MultipartFile file,
            @RequestParam("orgId") Integer orgId,
            HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.ofFailure(400, ref, "Logo file is required."));
        }
        if (orgId == null) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.ofFailure(400, ref, "Organization ID is required."));
        }

        try {
            String uploadDir = "uploads/organization-logos";
            Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(uploadPath);

            String extension = "";
            String originalFilename = file.getOriginalFilename();
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf('.'));
            }

            String filename = UUID.randomUUID().toString() + extension;
            Path targetPath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            String logoUrl = "/uploads/organization-logos/" + filename;
            OrganizationConfiguration updatedConfig = organizationConfigurationService.saveLogoForOrg(orgId, logoUrl);
            return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, updatedConfig));
        } catch (IOException e) {
            return ResponseEntity.status(500).body(ApiResponse.ofFailure(500, ref, "Unable to save logo file."));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(ApiResponse.ofFailure(400, ref, e.getMessage()));
        }
    }

    @GetMapping("/upload-logo/status")
    public ResponseEntity<ApiResponse<Map<String, Object>>> uploadLogoStatus(HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        Map<String, Object> status = new HashMap<>();
        
        try {
            Path uploadDir = Paths.get("uploads/organization-logos").toAbsolutePath().normalize();
            status.put("uploadDir", uploadDir.toString());
            status.put("uploadDirExists", Files.exists(uploadDir));
            status.put("uploadDirIsWritable", Files.isWritable(uploadDir));
            
            if (Files.exists(uploadDir)) {
                List<String> files = Files.walk(uploadDir)
                        .filter(Files::isRegularFile)
                        .map(p -> uploadDir.relativize(p).toString())
                        .limit(20)
                        .collect(Collectors.toList());
                status.put("filesInDirectory", files);
                status.put("totalFiles", Files.walk(uploadDir).filter(Files::isRegularFile).count());
            }
            
            return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, status));
        } catch (Exception e) {
            status.put("error", e.getMessage());
            return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, status));
        }
    }

    @GetMapping("/check-org-logos")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> checkOrgLogos(HttpServletRequest httpRequest) {
        String ref = httpRequest.getRequestURI();
        System.out.println("=== CHECKING ALL ORG LOGOS IN DATABASE ===");
        
        List<Map<String, Object>> results = new ArrayList<>();
        try {
            // Query database for first 10 org configs
            // Note: This is a basic check - modify based on your repository methods
            Map<String, Object> status = new HashMap<>();
            status.put("message", "Check backend logs for organization logo URLs. Debug endpoint returning this placeholder.");
            results.add(status);
            
            System.out.println("=== END LOGO CHECK ===");
        } catch (Exception e) {
            System.err.println("Error checking org logos: " + e.getMessage());
        }
        
        return ResponseEntity.ok(ApiResponse.ofSuccess(200, ref, results));
    }
}
