package com.dreport.service;

import com.dreport.entity.ReportTemplate;
import com.dreport.repository.ReportTemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 报表模板服务类
 * 实现报表模板的业务逻辑，包括模板创建、更新、查询等功能
 */
@Service
public class ReportTemplateService {

    @Autowired
    private ReportTemplateRepository reportTemplateRepository;

    /**
     * 创建报表模板
     */
    public ReportTemplate createReportTemplate(ReportTemplate reportTemplate) {
        reportTemplate.setCreateTime(new Date());
        reportTemplate.setUpdateTime(new Date());
        reportTemplate.setIsDeleted(0);
        return reportTemplateRepository.save(reportTemplate);
    }

    /**
     * 更新报表模板
     */
    public ReportTemplate updateReportTemplate(ReportTemplate reportTemplate) {
        reportTemplate.setUpdateTime(new Date());
        return reportTemplateRepository.save(reportTemplate);
    }

    /**
     * 根据ID查询报表模板
     */
    public Optional<ReportTemplate> getReportTemplateById(Long id) {
        return reportTemplateRepository.findById(id);
    }

    /**
     * 根据模板编码查询报表模板
     */
    public ReportTemplate getReportTemplateByCode(String templateCode) {
        return reportTemplateRepository.findByTemplateCode(templateCode);
    }

    /**
     * 查询所有启用的报表模板
     */
    public List<ReportTemplate> getAllEnabledReportTemplates() {
        return reportTemplateRepository.findByStatusAndIsDeleted(1, 0);
    }

    /**
     * 根据模板类型查询报表模板
     */
    public List<ReportTemplate> getReportTemplatesByType(String templateType) {
        return reportTemplateRepository.findByTemplateType(templateType);
    }

    /**
     * 禁用报表模板
     */
    public ReportTemplate disableReportTemplate(Long id) {
        Optional<ReportTemplate> reportTemplateOptional = reportTemplateRepository.findById(id);
        if (reportTemplateOptional.isPresent()) {
            ReportTemplate reportTemplate = reportTemplateOptional.get();
            reportTemplate.setStatus(0);
            reportTemplate.setUpdateTime(new Date());
            return reportTemplateRepository.save(reportTemplate);
        }
        return null;
    }

    /**
     * 启用报表模板
     */
    public ReportTemplate enableReportTemplate(Long id) {
        Optional<ReportTemplate> reportTemplateOptional = reportTemplateRepository.findById(id);
        if (reportTemplateOptional.isPresent()) {
            ReportTemplate reportTemplate = reportTemplateOptional.get();
            reportTemplate.setStatus(1);
            reportTemplate.setUpdateTime(new Date());
            return reportTemplateRepository.save(reportTemplate);
        }
        return null;
    }

    /**
     * 软删除报表模板
     */
    public ReportTemplate deleteReportTemplate(Long id) {
        Optional<ReportTemplate> reportTemplateOptional = reportTemplateRepository.findById(id);
        if (reportTemplateOptional.isPresent()) {
            ReportTemplate reportTemplate = reportTemplateOptional.get();
            reportTemplate.setIsDeleted(1);
            reportTemplate.setUpdateTime(new Date());
            return reportTemplateRepository.save(reportTemplate);
        }
        return null;
    }

    /**
     * 查询所有未删除的报表模板
     */
    public List<ReportTemplate> getAllReportTemplates() {
        return reportTemplateRepository.findAll();
    }

}