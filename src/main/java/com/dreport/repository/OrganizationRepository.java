package com.dreport.repository;

import com.dreport.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization, Long> {

    /**
     * 根据父机构ID查询子机构列表
     */
    List<Organization> findByParentId(Long parentId);

    /**
     * 根据机构类型查询机构列表
     */
    List<Organization> findByType(Integer type);

    /**
     * 根据机构编码查询机构
     */
    Organization findByCode(String code);

    /**
     * 根据机构状态查询机构列表
     */
    List<Organization> findByStatus(Integer status);

}