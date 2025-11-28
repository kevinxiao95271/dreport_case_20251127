package com.dreport.entity;

import lombok.Data;
import javax.persistence.*;

/**
 * 用户实体类
 */
@Data
@Entity
@Table(name = "sys_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 所属机构ID
     */
    private Long organizationId;

    /**
     * 所属机构名称（冗余字段）
     */
    private String organizationName;

    /**
     * 角色类型：1-管理员，2-填报人，3-审核人
     */
    private Integer roleType;

    /**
     * 手机号码
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;

    /**
     * 创建时间
     */
    private java.util.Date createTime;

    /**
     * 更新时间
     */
    private java.util.Date updateTime;

    /**
     * 最后登录时间
     */
    private java.util.Date lastLoginTime;

}