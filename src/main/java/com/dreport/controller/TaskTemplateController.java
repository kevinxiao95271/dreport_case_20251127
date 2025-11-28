package com.dreport.controller;

import com.dreport.entity.TaskTemplate;
import com.dreport.service.TaskTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 任务模板控制器
 * 处理任务模板的HTTP请求
 */
@RestController
@RequestMapping("/api/task-templates")
public class TaskTemplateController {

    @Autowired
    private TaskTemplateService taskTemplateService;

    /**
     * 创建任务模板
     */
    @PostMapping
    public ResponseEntity<TaskTemplate> createTaskTemplate(@RequestBody TaskTemplate taskTemplate) {
        TaskTemplate createdTemplate = taskTemplateService.createTaskTemplate(taskTemplate);
        return ResponseEntity.ok(createdTemplate);
    }

    /**
     * 更新任务模板
     */
    @PutMapping("/{id}")
    public ResponseEntity<TaskTemplate> updateTaskTemplate(@PathVariable Long id, @RequestBody TaskTemplate taskTemplate) {
        taskTemplate.setId(id);
        TaskTemplate updatedTemplate = taskTemplateService.updateTaskTemplate(taskTemplate);
        return ResponseEntity.ok(updatedTemplate);
    }

    /**
     * 根据ID查询任务模板
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskTemplate> getTaskTemplateById(@PathVariable Long id) {
        return taskTemplateService.getTaskTemplateById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 查询所有任务模板
     */
    @GetMapping
    public ResponseEntity<List<TaskTemplate>> getAllTaskTemplates() {
        List<TaskTemplate> taskTemplates = taskTemplateService.getAllTaskTemplates();
        return ResponseEntity.ok(taskTemplates);
    }

    /**
     * 根据状态查询任务模板
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskTemplate>> getTaskTemplatesByStatus(@PathVariable Integer status) {
        List<TaskTemplate> taskTemplates = taskTemplateService.getTaskTemplatesByStatus(status);
        return ResponseEntity.ok(taskTemplates);
    }

    /**
     * 根据周期类型查询任务模板
     */
    @GetMapping("/cycle-type/{cycleType}")
    public ResponseEntity<List<TaskTemplate>> getTaskTemplatesByCycleType(@PathVariable Integer cycleType) {
        List<TaskTemplate> taskTemplates = taskTemplateService.getTaskTemplatesByCycleType(cycleType);
        return ResponseEntity.ok(taskTemplates);
    }

    /**
     * 删除任务模板
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskTemplate(@PathVariable Long id) {
        taskTemplateService.deleteTaskTemplate(id);
        return ResponseEntity.noContent().build();
    }

}