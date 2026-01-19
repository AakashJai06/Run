package com.rms.internship.content_mgmt_service.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.rms.internship.content_mgmt_service.model.Template;
import com.rms.internship.content_mgmt_service.model.TemplateVersion;
import com.rms.internship.content_mgmt_service.repository.TemplateRepository;
import com.rms.internship.content_mgmt_service.repository.TemplateVersionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/templates")
public class TemplateController {
    private final TemplateRepository templateRepository;
    private final TemplateVersionRepository templateVersionRepository;
    private final ObjectMapper objectMapper;

    public TemplateController(
            TemplateRepository templateRepository,
            TemplateVersionRepository templateVersionRepository,
            ObjectMapper objectMapper) {
        this.templateRepository = templateRepository;
        this.templateVersionRepository = templateVersionRepository;
        this.objectMapper = objectMapper;
    }
    @PostMapping
    public ResponseEntity<Void> createTemplate(@RequestBody Map<String, Object> request){

        String templateName = (String) request.get("name");
        String description = (String) request.get("description");
        JsonNode schemaJson = objectMapper.convertValue(
                request.get("schemaJson"),
                JsonNode.class
        );

        if (templateRepository.existsByTemplateName(templateName)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        Template template = new Template();
        template.setTemplateName(templateName);
        template.setDescription(description);
        template.setActive(true);
        template.setDeleted(false);
        template.setCreatedBy("system");
        template.setCreatedAt(Instant.now());

        Template savedTemplate = templateRepository.save(template);

        TemplateVersion version = new TemplateVersion();
        version.setTemplate(savedTemplate);
        version.setVersionNumber(1);
        version.setSchemaJson(schemaJson);
        version.setCreatedAt(Instant.now());

        templateVersionRepository.save(version);

        return new ResponseEntity<>(HttpStatus.CREATED);

    }
    @PutMapping("/{templateId}")
    public ResponseEntity<Void> updateTemplate(@PathVariable Long templateId, @RequestBody Object request){
        return ResponseEntity.ok().build();
    }
    @GetMapping
    public ResponseEntity<Void> getAllTemplates(){
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{templateId}")
    public ResponseEntity<Void> getTemplateById(@PathVariable Long templateId){
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{templateId}/versions")
    public ResponseEntity<Void> getTemplateVersions(@PathVariable Long templateId){
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{templateId}/versions/{versionId}")
    public ResponseEntity<Void> getTemplateVersion(@PathVariable Long templateId, @PathVariable Long versionId){
        return ResponseEntity.ok().build();
    }
    @PatchMapping("/{templateId}/status")
    public ResponseEntity<Void> updateTemplateStatus(@PathVariable Long templateId, @RequestBody Object request){
        return ResponseEntity.noContent().build();
    }
    @DeleteMapping("/{templateId}")
    public ResponseEntity<Void> deleteTemplate(@PathVariable Long templateId){
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/{templateId}/recover")
    public ResponseEntity<Void> recoverTemplate(@PathVariable Long templateId){
        return ResponseEntity.noContent().build();
    }
}
