package com.dreport.entity;

import lombok.Data;
import javax.persistence.*;

/**
 * 字段字典实体类
 * 用于管理标准化字段，如ICD、手术编码、药品字典、疾病编码等
 */
@Data
@Entity
@Table(name = "sys_field_dictionary")
public class FieldDictionary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 字典类型编码
     */
    private String dictType;

    /**
     * 字典类型名称
     */
    private String dictName;

    /**
     * 字典项编码
     */
    private String itemCode;

    /**
     * 字典项名称
     */
    private String itemName;

    /**
     * 父级字典项ID
     */
    private Long parentId;

    /**
     * 字典项值
     */
    private String itemValue;

    /**
     * 排序字段
     */
    private Integer sortOrder;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;

    /**
     * 版本号
     */
    private String version;

    /**
     * 描述
     */
    private String description;

    /**
     * 创建时间
     */
    private java.util.Date createTime;

    /**
     * 更新时间
     */
    private java.util.Date updateTime;

}