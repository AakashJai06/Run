package com.rms.internship.content_mgmt_service.repository;

import com.rms.internship.content_mgmt_service.model.TemplateVersion;
import com.rms.internship.content_mgmt_service.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TemplateVersionRepository extends JpaRepository<TemplateVersion, Long> {
    List<TemplateVersion> findByTemplateOrderByVersionNumberDesc(Template template);
    Optional<TemplateVersion> findByTemplateAndVersionNumber(Template template, Integer versionNumber);
}
