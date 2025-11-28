package com.dreport.service;

import com.dreport.entity.TaskInstance;
import com.dreport.repository.TaskInstanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 任务实例服务类
 * 实现周期性任务下发和任务实例管理的核心逻辑
 */
@Service
public class TaskInstanceService {

    @Autowired
    private TaskInstanceRepository taskInstanceRepository;

    /**
     * 创建任务实例
     */
    public TaskInstance createTaskInstance(TaskInstance taskInstance) {
        taskInstance.setCreateTime(new Date());
        taskInstance.setUpdateTime(new Date());
        return taskInstanceRepository.save(taskInstance);
    }

    /**
     * 批量创建任务实例
     */
    public List<TaskInstance> batchCreateTaskInstances(List<TaskInstance> taskInstances) {
        for (TaskInstance taskInstance : taskInstances) {
            taskInstance.setCreateTime(new Date());
            taskInstance.setUpdateTime(new Date());
        }
        return taskInstanceRepository.saveAll(taskInstances);
    }

    /**
     * 更新任务实例
     */
    public TaskInstance updateTaskInstance(TaskInstance taskInstance) {
        taskInstance.setUpdateTime(new Date());
        return taskInstanceRepository.save(taskInstance);
    }

    /**
     * 根据ID查询任务实例
     */
    public Optional<TaskInstance> getTaskInstanceById(Long id) {
        return taskInstanceRepository.findById(id);
    }

    /**
     * 根据所属机构ID查询任务实例列表
     */
    public List<TaskInstance> getTaskInstancesByOrganizationId(Long organizationId) {
        return taskInstanceRepository.findByOrganizationId(organizationId);
    }

    /**
     * 根据状态查询任务实例列表
     */
    public List<TaskInstance> getTaskInstancesByStatus(Integer status) {
        return taskInstanceRepository.findByStatus(status);
    }

    /**
     * 根据期数查询任务实例列表
     */
    public List<TaskInstance> getTaskInstancesByPeriod(String period) {
        return taskInstanceRepository.findByPeriod(period);
    }

    /**
     * 更新任务实例状态
     */
    public TaskInstance updateTaskInstanceStatus(Long id, Integer status) {
        Optional<TaskInstance> taskInstanceOptional = taskInstanceRepository.findById(id);
        if (taskInstanceOptional.isPresent()) {
            TaskInstance taskInstance = taskInstanceOptional.get();
            taskInstance.setStatus(status);
            taskInstance.setUpdateTime(new Date());
            return taskInstanceRepository.save(taskInstance);
        }
        return null;
    }

    /**
     * 生成周期性任务实例
     * 核心逻辑：根据任务模板和周期设置，生成各期任务实例
     */
    public List<TaskInstance> generatePeriodicTaskInstances(Long templateId, List<Long> organizationIds, String period) {
        // TODO: 实现周期性任务实例生成逻辑
        // 1. 根据模板ID查询任务模板
        // 2. 遍历机构ID列表，为每个机构生成任务实例
        // 3. 设置任务期数、开始时间、截止时间等
        return null;
    }

}