package com.dreport.entity;

import lombok.Data;
import javax.persistence.*;

/**
 * 报表模板实体类
 * 用于管理报表模板、多表头结构和字段配置
 */
@Data
@Entity
@Table(name = "report_template")
public class ReportTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 模板名称
     */
    private String templateName;

    /**
     * 模板编码
     */
    private String templateCode;

    /**
     * 模板类型
     */
    private String templateType;

    /**
     * 表头结构JSON，用于动态渲染多表头
     */
    @Column(columnDefinition = "text")
    private String headerStructure;

    /**
     * 字段配置JSON，包括字段类型、校验规则、字典绑定等
     */
    @Column(columnDefinition = "text")
    private String fieldConfig;

    /**
     * 模板描述
     */
    private String description;

    /**
     * 版本号
     */
    private String version;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;

    /**
     * 创建人ID
     */
    private Long createUserId;

    /**
     * 创建时间
     */
    private java.util.Date createTime;

    /**
     * 更新时间
     */
    private java.util.Date updateTime;

    /**
     * 是否删除：0-未删除，1-已删除
     */
    private Integer isDeleted;

}