package com.dreport.service;

import com.dreport.entity.ReportData;
import com.dreport.repository.ReportDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 填报数据服务类
 * 实现填报数据的业务逻辑，包括数据提交、查询、校验等功能
 */
@Service
public class ReportDataService {

    @Autowired
    private ReportDataRepository reportDataRepository;

    /**
     * 保存填报数据
     */
    public ReportData saveReportData(ReportData reportData) {
        if (reportData.getId() == null) {
            reportData.setReportTime(new Date());
        }
        reportData.setUpdateTime(new Date());
        return reportDataRepository.save(reportData);
    }

    /**
     * 提交填报数据
     */
    public ReportData submitReportData(Long id) {
        Optional<ReportData> reportDataOptional = reportDataRepository.findById(id);
        if (reportDataOptional.isPresent()) {
            ReportData reportData = reportDataOptional.get();
            // 设置为已提交状态
            reportData.setStatus(1);
            reportData.setUpdateTime(new Date());
            return reportDataRepository.save(reportData);
        }
        return null;
    }

    /**
     * 根据ID查询填报数据
     */
    public Optional<ReportData> getReportDataById(Long id) {
        return reportDataRepository.findById(id);
    }

    /**
     * 根据任务实例ID查询填报数据
     */
    public List<ReportData> getReportDataByTaskInstanceId(Long taskInstanceId) {
        return reportDataRepository.findByTaskInstanceId(taskInstanceId);
    }

    /**
     * 根据所属机构ID查询填报数据列表
     */
    public List<ReportData> getReportDataByOrganizationId(Long organizationId) {
        return reportDataRepository.findByOrganizationId(organizationId);
    }

    /**
     * 根据状态查询填报数据列表
     */
    public List<ReportData> getReportDataByStatus(Integer status) {
        return reportDataRepository.findByStatus(status);
    }

    /**
     * 更新填报数据状态
     */
    public ReportData updateReportDataStatus(Long id, Integer status) {
        Optional<ReportData> reportDataOptional = reportDataRepository.findById(id);
        if (reportDataOptional.isPresent()) {
            ReportData reportData = reportDataOptional.get();
            reportData.setStatus(status);
            reportData.setUpdateTime(new Date());
            return reportDataRepository.save(reportData);
        }
        return null;
    }

    /**
     * 根据任务实例ID和所属机构ID查询填报数据
     */
    public ReportData getReportDataByTaskInstanceIdAndOrganizationId(Long taskInstanceId, Long organizationId) {
        return reportDataRepository.findByTaskInstanceIdAndOrganizationId(taskInstanceId, organizationId);
    }

    /**
     * 删除填报数据
     */
    public void deleteReportData(Long id) {
        reportDataRepository.deleteById(id);
    }

    /**
     * 字段校验逻辑
     * TODO: 实现具体的字段校验规则
     */
    public boolean validateReportData(String reportDataJson) {
        // 这里可以实现具体的字段校验逻辑，例如：
        // 1. 检查必填字段是否为空
        // 2. 检查数值字段是否符合范围要求
        // 3. 检查日期格式是否正确
        // 4. 检查字典字段是否符合标准
        return true;
    }

}