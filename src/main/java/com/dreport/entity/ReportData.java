package com.dreport.entity;

import lombok.Data;
import javax.persistence.*;

/**
 * 填报数据实体类
 * 用于存储各机构填报的数据
 */
@Data
@Entity
@Table(name = "report_data")
public class ReportData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 关联的任务实例ID
     */
    private Long taskInstanceId;

    /**
     * 所属机构ID
     */
    private Long organizationId;

    /**
     * 填报数据JSON，存储填报的表单数据
     */
    @Column(columnDefinition = "text")
    private String reportData;

    /**
     * 附件列表JSON，存储上传的附件信息
     */
    @Column(columnDefinition = "text")
    private String attachments;

    /**
     * 填报状态：0-未提交，1-已提交，2-已审核通过，3-已驳回
     */
    private Integer status;

    /**
     * 填报人ID
     */
    private Long reportUserId;

    /**
     * 填报时间
     */
    private java.util.Date reportTime;

    /**
     * 更新时间
     */
    private java.util.Date updateTime;

}