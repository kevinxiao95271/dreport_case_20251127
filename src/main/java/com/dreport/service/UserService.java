package com.dreport.service;

import com.dreport.entity.User;
import com.dreport.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 用户服务层
 * 实现用户的增删改查等业务逻辑
 */
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /**
     * 创建用户
     */
    public User createUser(User user) {
        return userRepository.save(user);
    }

    /**
     * 更新用户
     */
    public User updateUser(User user) {
        return userRepository.save(user);
    }

    /**
     * 根据ID查询用户
     */
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    /**
     * 查询所有用户
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * 根据用户名查询用户
     */
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    /**
     * 根据机构ID查询用户
     */
    public List<User> getUsersByOrganizationId(Long organizationId) {
        return userRepository.findByOrganizationId(organizationId);
    }

    /**
     * 根据角色类型查询用户
     */
    public List<User> getUsersByRoleType(Integer roleType) {
        return userRepository.findByRoleType(roleType);
    }

    /**
     * 启用用户
     */
    public User enableUser(Long id) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setStatus(1); // 1表示启用
            return userRepository.save(user);
        }
        return null;
    }

    /**
     * 禁用用户
     */
    public User disableUser(Long id) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setStatus(0); // 0表示禁用
            return userRepository.save(user);
        }
        return null;
    }

    /**
     * 删除用户
     */
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

}