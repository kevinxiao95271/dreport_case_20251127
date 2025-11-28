package com.dreport.entity;

import lombok.Data;
import javax.persistence.*;

/**
 * 任务模板实体类
 * 用于定义周期性任务的模板
 */
@Data
@Entity
@Table(name = "task_template")
public class TaskTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 任务名称
     */
    private String taskName;

    /**
     * 任务编码
     */
    private String taskCode;

    /**
     * 关联的报表模板ID
     */
    private Long templateId;

    /**
     * 任务描述
     */
    private String description;

    /**
     * 周期类型：1-每月，2-每季度，3-每年
     */
    private Integer cycleType;

    /**
     * 周期值：如每月15日，每季度第1个月15日
     */
    private String cycleValue;

    /**
     * 任务状态：0-禁用，1-启用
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

}