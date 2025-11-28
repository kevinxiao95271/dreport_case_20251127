package com.dreport.controller;

import com.dreport.entity.ReportData;
import com.dreport.service.ReportCenterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 报表中心控制器
 * 实现报表中心的REST API接口，包括数据汇总、统计分析和下钻等功能
 */
@RestController
@RequestMapping("/api/report-center")
public class ReportCenterController {

    @Autowired
    private ReportCenterService reportCenterService;

    /**
     * 获取所有填报数据
     */
    @GetMapping("/all")
    public ResponseEntity<List<ReportData>> getAllReportData() {
        List<ReportData> allData = reportCenterService.getAllReportData();
        return ResponseEntity.ok(allData);
    }

    /**
     * 根据机构层级汇总数据
     */
    @GetMapping("/aggregate/{level}")
    public ResponseEntity<Map<Object, Long>> aggregateDataByLevel(@PathVariable String level) {
        Map<Object, Long> aggregatedData = reportCenterService.aggregateDataByLevel(level);
        return ResponseEntity.ok(aggregatedData);
    }

    /**
     * 获取指定机构的数据
     */
    @GetMapping("/organization/{organizationId}")
    public ResponseEntity<List<ReportData>> getReportDataByOrganization(@PathVariable Long organizationId) {
        List<ReportData> data = reportCenterService.getReportDataByOrganization(organizationId);
        return ResponseEntity.ok(data);
    }

    /**
     * 根据机构ID和状态获取数据
     */
    @GetMapping("/organization/{organizationId}/status/{status}")
    public ResponseEntity<List<ReportData>> getReportDataByOrganizationAndStatus(
            @PathVariable Long organizationId, 
            @PathVariable Integer status) {
        List<ReportData> data = reportCenterService.getReportDataByOrganizationAndStatus(organizationId, status);
        return ResponseEntity.ok(data);
    }

    /**
     * 获取数据状态统计
     */
    @GetMapping("/statistics/status")
    public ResponseEntity<Map<Integer, Long>> getReportDataStatusStatistics() {
        Map<Integer, Long> statusStats = reportCenterService.getReportDataStatusStatistics();
        return ResponseEntity.ok(statusStats);
    }

    /**
     * 根据任务实例ID获取数据汇总
     */
    @GetMapping("/task/{taskInstanceId}/aggregate")
    public ResponseEntity<Map<String, Object>> aggregateDataByTaskInstanceId(@PathVariable Long taskInstanceId) {
        Map<String, Object> aggregatedData = reportCenterService.aggregateDataByTaskInstanceId(taskInstanceId);
        return ResponseEntity.ok(aggregatedData);
    }

    /**
     * 获取填报数据详情
     */
    @GetMapping("/detail/{id}")
    public ResponseEntity<ReportData> getReportDataById(@PathVariable Long id) {
        ReportData data = reportCenterService.getReportDataById(id);
        if (data != null) {
            return ResponseEntity.ok(data);
        }
        return ResponseEntity.notFound().build();
    }

}