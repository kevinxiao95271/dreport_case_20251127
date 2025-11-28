package com.dreport.controller;

import com.dreport.entity.ReportData;
import com.dreport.service.ReportDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 填报数据控制器
 * 实现填报数据的REST API接口，包括数据提交、查询、更新等功能
 */
@RestController
@RequestMapping("/api/report-data")
public class ReportDataController {

    @Autowired
    private ReportDataService reportDataService;

    /**
     * 保存填报数据（草稿）
     */
    @PostMapping
    public ResponseEntity<ReportData> saveReportData(@RequestBody ReportData reportData) {
        ReportData savedData = reportDataService.saveReportData(reportData);
        return ResponseEntity.ok(savedData);
    }

    /**
     * 提交填报数据
     */
    @PutMapping("/{id}/submit")
    public ResponseEntity<ReportData> submitReportData(@PathVariable Long id) {
        ReportData submittedData = reportDataService.submitReportData(id);
        if (submittedData != null) {
            return ResponseEntity.ok(submittedData);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 根据ID查询填报数据
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReportData> getReportDataById(@PathVariable Long id) {
        return reportDataService.getReportDataById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 根据任务实例ID查询填报数据
     */
    @GetMapping("/task-instance/{taskInstanceId}")
    public ResponseEntity<List<ReportData>> getReportDataByTaskInstanceId(@PathVariable Long taskInstanceId) {
        List<ReportData> reportDataList = reportDataService.getReportDataByTaskInstanceId(taskInstanceId);
        return ResponseEntity.ok(reportDataList);
    }

    /**
     * 根据所属机构ID查询填报数据列表
     */
    @GetMapping("/organization/{organizationId}")
    public ResponseEntity<List<ReportData>> getReportDataByOrganizationId(@PathVariable Long organizationId) {
        List<ReportData> reportDataList = reportDataService.getReportDataByOrganizationId(organizationId);
        return ResponseEntity.ok(reportDataList);
    }

    /**
     * 根据状态查询填报数据列表
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ReportData>> getReportDataByStatus(@PathVariable Integer status) {
        List<ReportData> reportDataList = reportDataService.getReportDataByStatus(status);
        return ResponseEntity.ok(reportDataList);
    }

    /**
     * 根据任务实例ID和所属机构ID查询填报数据
     */
    @GetMapping("/task-instance/{taskInstanceId}/organization/{organizationId}")
    public ResponseEntity<ReportData> getReportDataByTaskInstanceIdAndOrganizationId(
            @PathVariable Long taskInstanceId, @PathVariable Long organizationId) {
        ReportData reportData = reportDataService.getReportDataByTaskInstanceIdAndOrganizationId(taskInstanceId, organizationId);
        if (reportData != null) {
            return ResponseEntity.ok(reportData);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 更新填报数据状态
     */
    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<ReportData> updateReportDataStatus(@PathVariable Long id, @PathVariable Integer status) {
        ReportData updatedData = reportDataService.updateReportDataStatus(id, status);
        if (updatedData != null) {
            return ResponseEntity.ok(updatedData);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 删除填报数据
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReportData(@PathVariable Long id) {
        reportDataService.deleteReportData(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * 校验填报数据
     */
    @PostMapping("/validate")
    public ResponseEntity<Boolean> validateReportData(@RequestBody String reportDataJson) {
        boolean isValid = reportDataService.validateReportData(reportDataJson);
        return ResponseEntity.ok(isValid);
    }

}