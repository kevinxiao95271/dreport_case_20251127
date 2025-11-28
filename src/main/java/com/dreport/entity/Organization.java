package com.dreport.entity;

import lombok.Data;
import javax.persistence.*;
import java.util.List;

/**
 * 组织机构实体类
 * 按省市区层级机构管理
 */
@Data
@Entity
@Table(name = "sys_organization")
public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 机构名称
     */
    private String name;

    /**
     * 机构编码
     */
    private String code;

    /**
     * 机构类型：1-省，2-市，3-区，4-医院，5-科室
     */
    private Integer type;

    /**
     * 上级机构ID
     */
    private Long parentId;

    /**
     * 机构层级路径，如：1/2/3
     */
    private String path;

    /**
     * 机构地址
     */
    private String address;

    /**
     * 联系人
     */
    private String contactPerson;

    /**
     * 联系电话
     */
    private String contactPhone;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;

    /**
     * 排序字段
     */
    private Integer sortOrder;

    /**
     * 创建时间
     */
    private java.util.Date createTime;

    /**
     * 更新时间
     */
    private java.util.Date updateTime;

    /**
     * 子机构列表（用于树形结构）
     */
    @Transient
    private List<Organization> children;

}