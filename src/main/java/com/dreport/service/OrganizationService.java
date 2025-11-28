package com.dreport.service;

import com.dreport.entity.Organization;
import com.dreport.repository.OrganizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 组织机构服务层
 * 实现组织机构的增删改查等业务逻辑
 */
@Service
public class OrganizationService {

    @Autowired
    private OrganizationRepository organizationRepository;

    /**
     * 创建组织机构
     */
    public Organization createOrganization(Organization organization) {
        return organizationRepository.save(organization);
    }

    /**
     * 更新组织机构
     */
    public Organization updateOrganization(Organization organization) {
        return organizationRepository.save(organization);
    }

    /**
     * 根据ID查询组织机构
     */
    public Optional<Organization> getOrganizationById(Long id) {
        return organizationRepository.findById(id);
    }

    /**
     * 查询所有组织机构
     */
    public List<Organization> getAllOrganizations() {
        return organizationRepository.findAll();
    }

    /**
     * 根据父级ID查询子组织机构
     */
    public List<Organization> getOrganizationsByParentId(Long parentId) {
        return organizationRepository.findByParentId(parentId);
    }

    /**
     * 根据类型查询组织机构
     */
    public List<Organization> getOrganizationsByType(Integer type) {
        return organizationRepository.findByType(type);
    }

    /**
     * 根据编码查询组织机构
     */
    public Organization getOrganizationByCode(String code) {
        return organizationRepository.findByCode(code);
    }

    /**
     * 启用组织机构
     */
    public Organization enableOrganization(Long id) {
        Optional<Organization> organizationOpt = organizationRepository.findById(id);
        if (organizationOpt.isPresent()) {
            Organization organization = organizationOpt.get();
            organization.setStatus(1); // 1表示启用
            return organizationRepository.save(organization);
        }
        return null;
    }

    /**
     * 禁用组织机构
     */
    public Organization disableOrganization(Long id) {
        Optional<Organization> organizationOpt = organizationRepository.findById(id);
        if (organizationOpt.isPresent()) {
            Organization organization = organizationOpt.get();
            organization.setStatus(0); // 0表示禁用
            return organizationRepository.save(organization);
        }
        return null;
    }

    /**
     * 删除组织机构
     */
    public void deleteOrganization(Long id) {
        organizationRepository.deleteById(id);
    }

}