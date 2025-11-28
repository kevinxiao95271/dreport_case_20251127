package com.dreport.controller;

import com.dreport.entity.User;
import com.dreport.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户控制器
 * 实现用户的REST API接口，包括增删改查等功能
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 创建用户
     */
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        return ResponseEntity.ok(createdUser);
    }

    /**
     * 更新用户
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        User updatedUser = userService.updateUser(user);
        return ResponseEntity.ok(updatedUser);
    }

    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 查询所有用户
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * 根据用户名查询用户
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        User user = userService.getUserByUsername(username);
        if (user != null) {
            return ResponseEntity.ok(user);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 根据机构ID查询用户
     */
    @GetMapping("/organization/{organizationId}")
    public ResponseEntity<List<User>> getUsersByOrganizationId(@PathVariable Long organizationId) {
        List<User> users = userService.getUsersByOrganizationId(organizationId);
        return ResponseEntity.ok(users);
    }

    /**
     * 根据角色类型查询用户
     */
    @GetMapping("/role/{roleType}")
    public ResponseEntity<List<User>> getUsersByRoleType(@PathVariable Integer roleType) {
        List<User> users = userService.getUsersByRoleType(roleType);
        return ResponseEntity.ok(users);
    }

    /**
     * 启用用户
     */
    @PutMapping("/{id}/enable")
    public ResponseEntity<User> enableUser(@PathVariable Long id) {
        User enabledUser = userService.enableUser(id);
        if (enabledUser != null) {
            return ResponseEntity.ok(enabledUser);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 禁用用户
     */
    @PutMapping("/{id}/disable")
    public ResponseEntity<User> disableUser(@PathVariable Long id) {
        User disabledUser = userService.disableUser(id);
        if (disabledUser != null) {
            return ResponseEntity.ok(disabledUser);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

}