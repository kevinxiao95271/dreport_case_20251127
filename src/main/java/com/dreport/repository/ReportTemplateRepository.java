package com.dreport.repository;

import com.dreport.entity.ReportTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportTemplateRepository extends JpaRepository<ReportTemplate, Long> {

    /**
     * 根据模板名称查询模板
     */
    ReportTemplate findByTemplateName(String templateName);

    /**
     * 根据模板编码查询模板
     */
    ReportTemplate findByTemplateCode(String templateCode);

    /**
     * 根据模板类型查询模板列表
     */
    List<ReportTemplate> findByTemplateType(String templateType);

    /**
     * 根据状态查询模板列表
     */
    List<ReportTemplate> findByStatus(Integer status);

    /**
     * 根据状态和是否删除查询模板列表
     */
    List<ReportTemplate> findByStatusAndIsDeleted(Integer status, Integer isDeleted);

}