package com.dreport.service;

import com.dreport.entity.TaskTemplate;
import com.dreport.repository.TaskTemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 任务模板服务类
 * 实现任务模板的业务逻辑
 */
@Service
public class TaskTemplateService {

    @Autowired
    private TaskTemplateRepository taskTemplateRepository;

    /**
     * 创建任务模板
     */
    public TaskTemplate createTaskTemplate(TaskTemplate taskTemplate) {
        taskTemplate.setCreateTime(new Date());
        taskTemplate.setUpdateTime(new Date());
        return taskTemplateRepository.save(taskTemplate);
    }

    /**
     * 更新任务模板
     */
    public TaskTemplate updateTaskTemplate(TaskTemplate taskTemplate) {
        taskTemplate.setUpdateTime(new Date());
        return taskTemplateRepository.save(taskTemplate);
    }

    /**
     * 根据ID查询任务模板
     */
    public Optional<TaskTemplate> getTaskTemplateById(Long id) {
        return taskTemplateRepository.findById(id);
    }

    /**
     * 查询所有任务模板
     */
    public List<TaskTemplate> getAllTaskTemplates() {
        return taskTemplateRepository.findAll();
    }

    /**
     * 根据状态查询任务模板
     */
    public List<TaskTemplate> getTaskTemplatesByStatus(Integer status) {
        return taskTemplateRepository.findByStatus(status);
    }

    /**
     * 删除任务模板
     */
    public void deleteTaskTemplate(Long id) {
        taskTemplateRepository.deleteById(id);
    }

    /**
     * 根据周期类型查询任务模板
     */
    public List<TaskTemplate> getTaskTemplatesByCycleType(Integer cycleType) {
        return taskTemplateRepository.findByCycleType(cycleType);
    }

}