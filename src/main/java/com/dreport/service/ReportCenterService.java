package com.dreport.service;

import com.dreport.entity.ReportData;
import com.dreport.repository.ReportDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 报表中心服务层
 * 实现数据汇总、统计分析和下钻等核心功能
 */
@Service
public class ReportCenterService {

    @Autowired
    private ReportDataRepository reportDataRepository;

    /**
     * 获取所有填报数据
     */
    public List<ReportData> getAllReportData() {
        return reportDataRepository.findAll();
    }

    /**
     * 根据机构层级汇总数据
     * @param level 机构层级：province/city/district/institution
     * @return 按层级汇总的数据
     */
    public Map<Object, Long> aggregateDataByLevel(String level) {
        List<ReportData> allData = reportDataRepository.findAll();
        
        switch (level.toLowerCase()) {
            case "province":
                // 按省份汇总
                return allData.stream()
                        .collect(Collectors.groupingBy(
                                data -> getProvinceFromOrganizationId(data.getOrganizationId()),
                                Collectors.counting()
                        ));
            case "city":
                // 按城市汇总
                return allData.stream()
                        .collect(Collectors.groupingBy(
                                data -> getCityFromOrganizationId(data.getOrganizationId()),
                                Collectors.counting()
                        ));
            case "district":
                // 按区县汇总
                return allData.stream()
                        .collect(Collectors.groupingBy(
                                data -> getDistrictFromOrganizationId(data.getOrganizationId()),
                                Collectors.counting()
                        ));
            case "institution":
                // 按机构汇总
                return allData.stream()
                        .collect(Collectors.groupingBy(
                                ReportData::getOrganizationId,
                                Collectors.counting()
                        ));
            default:
                throw new IllegalArgumentException("Invalid level: " + level);
        }
    }

    /**
     * 获取指定机构的数据
     */
    public List<ReportData> getReportDataByOrganization(Long organizationId) {
        return reportDataRepository.findByOrganizationId(organizationId);
    }

    /**
     * 根据机构ID和状态获取数据
     */
    public List<ReportData> getReportDataByOrganizationAndStatus(Long organizationId, Integer status) {
        List<ReportData> allData = reportDataRepository.findByOrganizationId(organizationId);
        return allData.stream()
                .filter(data -> data.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    /**
     * 获取数据状态统计
     */
    public Map<Integer, Long> getReportDataStatusStatistics() {
        List<ReportData> allData = reportDataRepository.findAll();
        return allData.stream()
                .collect(Collectors.groupingBy(ReportData::getStatus, Collectors.counting()));
    }

    /**
     * 从机构ID中提取省份信息（示例实现，实际需根据机构ID规则调整）
     */
    private String getProvinceFromOrganizationId(Long organizationId) {
        // 示例：假设机构ID前2位代表省份
        return String.valueOf(organizationId).substring(0, 2);
    }

    /**
     * 从机构ID中提取城市信息（示例实现，实际需根据机构ID规则调整）
     */
    private String getCityFromOrganizationId(Long organizationId) {
        // 示例：假设机构ID前4位代表城市
        return String.valueOf(organizationId).substring(0, 4);
    }

    /**
     * 从机构ID中提取区县信息（示例实现，实际需根据机构ID规则调整）
     */
    private String getDistrictFromOrganizationId(Long organizationId) {
        // 示例：假设机构ID前6位代表区县
        return String.valueOf(organizationId).substring(0, 6);
    }

    /**
     * 根据任务实例ID获取数据并汇总
     */
    public Map<String, Object> aggregateDataByTaskInstanceId(Long taskInstanceId) {
        List<ReportData> taskData = reportDataRepository.findByTaskInstanceId(taskInstanceId);
        
        // 汇总逻辑：可以根据实际需求扩展，例如计算平均值、总和等
        Map<String, Object> result = new java.util.HashMap<>();
        result.put("totalRecords", taskData.size());
        result.put("statusStatistics", taskData.stream()
                .collect(Collectors.groupingBy(ReportData::getStatus, Collectors.counting())));
        result.put("organizationStatistics", taskData.stream()
                .collect(Collectors.groupingBy(ReportData::getOrganizationId, Collectors.counting())));
        
        return result;
    }

    /**
     * 获取填报数据详情
     */
    public ReportData getReportDataById(Long id) {
        return reportDataRepository.findById(id).orElse(null);
    }

}