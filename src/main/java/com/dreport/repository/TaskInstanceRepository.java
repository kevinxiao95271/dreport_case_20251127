package com.dreport.repository;

import com.dreport.entity.TaskInstance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskInstanceRepository extends JpaRepository<TaskInstance, Long> {

    /**
     * 根据模板ID查询任务实例列表
     */
    List<TaskInstance> findByTemplateId(Long templateId);

    /**
     * 根据所属机构ID查询任务实例列表
     */
    List<TaskInstance> findByOrganizationId(Long organizationId);

    /**
     * 根据状态查询任务实例列表
     */
    List<TaskInstance> findByStatus(Integer status);

    /**
     * 根据期数查询任务实例列表
     */
    List<TaskInstance> findByPeriod(String period);

    /**
     * 根据模板ID和所属机构ID查询任务实例
     */
    TaskInstance findByTemplateIdAndOrganizationId(Long templateId, Long organizationId);

}