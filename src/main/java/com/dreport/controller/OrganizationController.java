package com.dreport.controller;

import com.dreport.entity.Organization;
import com.dreport.service.OrganizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 组织机构控制器
 * 实现组织机构的REST API接口，包括增删改查等功能
 */
@RestController
@RequestMapping("/api/organizations")
public class OrganizationController {

    @Autowired
    private OrganizationService organizationService;

    /**
     * 创建组织机构
     */
    @PostMapping
    public ResponseEntity<Organization> createOrganization(@RequestBody Organization organization) {
        Organization createdOrganization = organizationService.createOrganization(organization);
        return ResponseEntity.ok(createdOrganization);
    }

    /**
     * 更新组织机构
     */
    @PutMapping("/{id}")
    public ResponseEntity<Organization> updateOrganization(@PathVariable Long id, @RequestBody Organization organization) {
        organization.setId(id);
        Organization updatedOrganization = organizationService.updateOrganization(organization);
        return ResponseEntity.ok(updatedOrganization);
    }

    /**
     * 根据ID查询组织机构
     */
    @GetMapping("/{id}")
    public ResponseEntity<Organization> getOrganizationById(@PathVariable Long id) {
        return organizationService.getOrganizationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 查询所有组织机构
     */
    @GetMapping
    public ResponseEntity<List<Organization>> getAllOrganizations() {
        List<Organization> organizations = organizationService.getAllOrganizations();
        return ResponseEntity.ok(organizations);
    }

    /**
     * 根据父级ID查询子组织机构
     */
    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<Organization>> getOrganizationsByParentId(@PathVariable Long parentId) {
        List<Organization> organizations = organizationService.getOrganizationsByParentId(parentId);
        return ResponseEntity.ok(organizations);
    }

    /**
     * 根据类型查询组织机构
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Organization>> getOrganizationsByType(@PathVariable Integer type) {
        List<Organization> organizations = organizationService.getOrganizationsByType(type);
        return ResponseEntity.ok(organizations);
    }

    /**
     * 根据编码查询组织机构
     */
    @GetMapping("/code/{code}")
    public ResponseEntity<Organization> getOrganizationByCode(@PathVariable String code) {
        Organization organization = organizationService.getOrganizationByCode(code);
        if (organization != null) {
            return ResponseEntity.ok(organization);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 启用组织机构
     */
    @PutMapping("/{id}/enable")
    public ResponseEntity<Organization> enableOrganization(@PathVariable Long id) {
        Organization enabledOrganization = organizationService.enableOrganization(id);
        if (enabledOrganization != null) {
            return ResponseEntity.ok(enabledOrganization);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 禁用组织机构
     */
    @PutMapping("/{id}/disable")
    public ResponseEntity<Organization> disableOrganization(@PathVariable Long id) {
        Organization disabledOrganization = organizationService.disableOrganization(id);
        if (disabledOrganization != null) {
            return ResponseEntity.ok(disabledOrganization);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 删除组织机构
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrganization(@PathVariable Long id) {
        organizationService.deleteOrganization(id);
        return ResponseEntity.noContent().build();
    }

}