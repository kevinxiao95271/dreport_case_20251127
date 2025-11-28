package com.dreport.controller;

import com.dreport.entity.ReportTemplate;
import com.dreport.service.ReportTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 报表模板控制器
 * 实现报表模板的REST API接口，包括模板创建、更新、查询等功能
 */
@RestController
@RequestMapping("/api/report-templates")
public class ReportTemplateController {

    @Autowired
    private ReportTemplateService reportTemplateService;

    /**
     * 创建报表模板
     */
    @PostMapping
    public ResponseEntity<ReportTemplate> createReportTemplate(@RequestBody ReportTemplate reportTemplate) {
        ReportTemplate createdTemplate = reportTemplateService.createReportTemplate(reportTemplate);
        return ResponseEntity.ok(createdTemplate);
    }

    /**
     * 更新报表模板
     */
    @PutMapping("/{id}")
    public ResponseEntity<ReportTemplate> updateReportTemplate(@PathVariable Long id, @RequestBody ReportTemplate reportTemplate) {
        reportTemplate.setId(id);
        ReportTemplate updatedTemplate = reportTemplateService.updateReportTemplate(reportTemplate);
        return ResponseEntity.ok(updatedTemplate);
    }

    /**
     * 根据ID查询报表模板
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReportTemplate> getReportTemplateById(@PathVariable Long id) {
        return reportTemplateService.getReportTemplateById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 根据模板编码查询报表模板
     */
    @GetMapping("/code/{templateCode}")
    public ResponseEntity<ReportTemplate> getReportTemplateByCode(@PathVariable String templateCode) {
        ReportTemplate reportTemplate = reportTemplateService.getReportTemplateByCode(templateCode);
        if (reportTemplate != null) {
            return ResponseEntity.ok(reportTemplate);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 查询所有启用的报表模板
     */
    @GetMapping("/enabled")
    public ResponseEntity<List<ReportTemplate>> getAllEnabledReportTemplates() {
        List<ReportTemplate> reportTemplates = reportTemplateService.getAllEnabledReportTemplates();
        return ResponseEntity.ok(reportTemplates);
    }

    /**
     * 根据模板类型查询报表模板
     */
    @GetMapping("/type/{templateType}")
    public ResponseEntity<List<ReportTemplate>> getReportTemplatesByType(@PathVariable String templateType) {
        List<ReportTemplate> reportTemplates = reportTemplateService.getReportTemplatesByType(templateType);
        return ResponseEntity.ok(reportTemplates);
    }

    /**
     * 查询所有报表模板
     */
    @GetMapping
    public ResponseEntity<List<ReportTemplate>> getAllReportTemplates() {
        List<ReportTemplate> reportTemplates = reportTemplateService.getAllReportTemplates();
        return ResponseEntity.ok(reportTemplates);
    }

    /**
     * 禁用报表模板
     */
    @PutMapping("/{id}/disable")
    public ResponseEntity<ReportTemplate> disableReportTemplate(@PathVariable Long id) {
        ReportTemplate disabledTemplate = reportTemplateService.disableReportTemplate(id);
        if (disabledTemplate != null) {
            return ResponseEntity.ok(disabledTemplate);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 启用报表模板
     */
    @PutMapping("/{id}/enable")
    public ResponseEntity<ReportTemplate> enableReportTemplate(@PathVariable Long id) {
        ReportTemplate enabledTemplate = reportTemplateService.enableReportTemplate(id);
        if (enabledTemplate != null) {
            return ResponseEntity.ok(enabledTemplate);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 删除报表模板（软删除）
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ReportTemplate> deleteReportTemplate(@PathVariable Long id) {
        ReportTemplate deletedTemplate = reportTemplateService.deleteReportTemplate(id);
        if (deletedTemplate != null) {
            return ResponseEntity.ok(deletedTemplate);
        }
        return ResponseEntity.notFound().build();
    }

}