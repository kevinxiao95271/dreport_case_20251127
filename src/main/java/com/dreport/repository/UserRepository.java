package com.dreport.repository;

import com.dreport.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * 根据用户名查询用户
     */
    User findByUsername(String username);

    /**
     * 根据所属机构ID查询用户列表
     */
    List<User> findByOrganizationId(Long organizationId);

    /**
     * 根据角色类型查询用户列表
     */
    List<User> findByRoleType(Integer roleType);

    /**
     * 根据状态查询用户列表
     */
    List<User> findByStatus(Integer status);

    /**
     * 根据手机号码查询用户
     */
    User findByPhone(String phone);

}