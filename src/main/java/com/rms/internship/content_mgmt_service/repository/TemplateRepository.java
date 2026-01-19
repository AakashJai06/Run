package com.rms.internship.content_mgmt_service.repository;

import com.rms.internship.content_mgmt_service.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TemplateRepository extends JpaRepository<Template, Long> {
    Optional<Template> findByTemplateName(String templateName);
    boolean existsByTemplateName(String templateName);
    Optional<Template> findByTemplateIdAndIsDeletedFalse(Long templateId);
}
