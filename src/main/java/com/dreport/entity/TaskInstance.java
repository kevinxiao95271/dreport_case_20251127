package com.dreport.entity;

import lombok.Data;
import javax.persistence.*;

/**
 * 任务实例实体类
 * 用于存储自动生成的各期任务
 */
@Data
@Entity
@Table(name = "task_instance")
public class TaskInstance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 关联的任务模板ID
     */
    private Long templateId;

    /**
     * 任务名称
     */
    private String taskName;

    /**
     * 任务期数，如202501，2025Q1
     */
    private String period;

    /**
     * 所属机构ID
     */
    private Long organizationId;

    /**
     * 所属机构名称
     */
    private String organizationName;

    /**
     * 任务状态：0-未开始，1-进行中，2-已完成，3-已逾期，4-已驳回
     */
    private Integer status;

    /**
     * 开始时间
     */
    private java.util.Date startTime;

    /**
     * 截止时间
     */
    private java.util.Date endTime;

    /**
     * 填报人ID
     */
    private Long reportUserId;

    /**
     * 提交时间
     */
    private java.util.Date submitTime;

    /**
     * 审核人ID
     */
    private Long auditUserId;

    /**
     * 审核时间
     */
    private java.util.Date auditTime;

    /**
     * 审核意见
     */
    private String auditOpinion;

    /**
     * 创建时间
     */
    private java.util.Date createTime;

    /**
     * 更新时间
     */
    private java.util.Date updateTime;

}