package com.dreport.repository;

import com.dreport.entity.TaskTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskTemplateRepository extends JpaRepository<TaskTemplate, Long> {

    /**
     * 根据任务名称查询任务模板
     */
    TaskTemplate findByTaskName(String taskName);

    /**
     * 根据任务编码查询任务模板
     */
    TaskTemplate findByTaskCode(String taskCode);

    /**
     * 根据状态查询任务模板列表
     */
    List<TaskTemplate> findByStatus(Integer status);

    /**
     * 根据周期类型查询任务模板列表
     */
    List<TaskTemplate> findByCycleType(Integer cycleType);

}