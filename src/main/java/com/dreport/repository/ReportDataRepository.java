package com.dreport.repository;

import com.dreport.entity.ReportData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportDataRepository extends JpaRepository<ReportData, Long> {

    /**
     * 根据任务实例ID查询填报数据
     */
    List<ReportData> findByTaskInstanceId(Long taskInstanceId);

    /**
     * 根据所属机构ID查询填报数据列表
     */
    List<ReportData> findByOrganizationId(Long organizationId);

    /**
     * 根据状态查询填报数据列表
     */
    List<ReportData> findByStatus(Integer status);

    /**
     * 根据任务实例ID和所属机构ID查询填报数据
     */
    ReportData findByTaskInstanceIdAndOrganizationId(Long taskInstanceId, Long organizationId);

}