package com.dreport.controller;

import com.dreport.entity.TaskInstance;
import com.dreport.service.TaskInstanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 任务实例控制器
 * 处理任务实例的HTTP请求
 */
@RestController
@RequestMapping("/api/task-instances")
public class TaskInstanceController {

    @Autowired
    private TaskInstanceService taskInstanceService;

    /**
     * 创建任务实例
     */
    @PostMapping
    public ResponseEntity<TaskInstance> createTaskInstance(@RequestBody TaskInstance taskInstance) {
        TaskInstance createdInstance = taskInstanceService.createTaskInstance(taskInstance);
        return ResponseEntity.ok(createdInstance);
    }

    /**
     * 批量创建任务实例
     */
    @PostMapping("/batch")
    public ResponseEntity<List<TaskInstance>> batchCreateTaskInstances(@RequestBody List<TaskInstance> taskInstances) {
        List<TaskInstance> createdInstances = taskInstanceService.batchCreateTaskInstances(taskInstances);
        return ResponseEntity.ok(createdInstances);
    }

    /**
     * 更新任务实例
     */
    @PutMapping("/{id}")
    public ResponseEntity<TaskInstance> updateTaskInstance(@PathVariable Long id, @RequestBody TaskInstance taskInstance) {
        taskInstance.setId(id);
        TaskInstance updatedInstance = taskInstanceService.updateTaskInstance(taskInstance);
        return ResponseEntity.ok(updatedInstance);
    }

    /**
     * 根据ID查询任务实例
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskInstance> getTaskInstanceById(@PathVariable Long id) {
        return taskInstanceService.getTaskInstanceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 根据所属机构ID查询任务实例列表
     */
    @GetMapping("/organization/{organizationId}")
    public ResponseEntity<List<TaskInstance>> getTaskInstancesByOrganizationId(@PathVariable Long organizationId) {
        List<TaskInstance> taskInstances = taskInstanceService.getTaskInstancesByOrganizationId(organizationId);
        return ResponseEntity.ok(taskInstances);
    }

    /**
     * 根据状态查询任务实例列表
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskInstance>> getTaskInstancesByStatus(@PathVariable Integer status) {
        List<TaskInstance> taskInstances = taskInstanceService.getTaskInstancesByStatus(status);
        return ResponseEntity.ok(taskInstances);
    }

    /**
     * 根据期数查询任务实例列表
     */
    @GetMapping("/period/{period}")
    public ResponseEntity<List<TaskInstance>> getTaskInstancesByPeriod(@PathVariable String period) {
        List<TaskInstance> taskInstances = taskInstanceService.getTaskInstancesByPeriod(period);
        return ResponseEntity.ok(taskInstances);
    }

    /**
     * 更新任务实例状态
     */
    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<TaskInstance> updateTaskInstanceStatus(@PathVariable Long id, @PathVariable Integer status) {
        TaskInstance updatedInstance = taskInstanceService.updateTaskInstanceStatus(id, status);
        if (updatedInstance != null) {
            return ResponseEntity.ok(updatedInstance);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 生成周期性任务实例
     */
    @PostMapping("/generate")
    public ResponseEntity<List<TaskInstance>> generatePeriodicTaskInstances(
            @RequestParam Long templateId,
            @RequestParam List<Long> organizationIds,
            @RequestParam String period) {
        List<TaskInstance> generatedInstances = taskInstanceService.generatePeriodicTaskInstances(templateId, organizationIds, period);
        return ResponseEntity.ok(generatedInstances);
    }

}