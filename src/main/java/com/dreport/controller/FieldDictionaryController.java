package com.dreport.controller;

import com.dreport.entity.FieldDictionary;
import com.dreport.service.FieldDictionaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 字段字典控制器
 * 实现字段字典的REST API接口，包括字典项的创建、查询、更新等功能
 */
@RestController
@RequestMapping("/api/field-dictionaries")
public class FieldDictionaryController {

    @Autowired
    private FieldDictionaryService fieldDictionaryService;

    /**
     * 创建字段字典项
     */
    @PostMapping
    public ResponseEntity<FieldDictionary> createFieldDictionary(@RequestBody FieldDictionary fieldDictionary) {
        FieldDictionary createdDictionary = fieldDictionaryService.createFieldDictionary(fieldDictionary);
        return ResponseEntity.ok(createdDictionary);
    }

    /**
     * 批量创建字段字典项
     */
    @PostMapping("/batch")
    public ResponseEntity<List<FieldDictionary>> batchCreateFieldDictionaries(@RequestBody List<FieldDictionary> fieldDictionaries) {
        List<FieldDictionary> createdDictionaries = fieldDictionaryService.batchCreateFieldDictionaries(fieldDictionaries);
        return ResponseEntity.ok(createdDictionaries);
    }

    /**
     * 更新字段字典项
     */
    @PutMapping("/{id}")
    public ResponseEntity<FieldDictionary> updateFieldDictionary(@PathVariable Long id, @RequestBody FieldDictionary fieldDictionary) {
        fieldDictionary.setId(id);
        FieldDictionary updatedDictionary = fieldDictionaryService.updateFieldDictionary(fieldDictionary);
        return ResponseEntity.ok(updatedDictionary);
    }

    /**
     * 根据ID查询字段字典项
     */
    @GetMapping("/{id}")
    public ResponseEntity<FieldDictionary> getFieldDictionaryById(@PathVariable Long id) {
        return fieldDictionaryService.getFieldDictionaryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 根据字典类型查询字典项列表
     */
    @GetMapping("/type/{dictType}")
    public ResponseEntity<List<FieldDictionary>> getFieldDictionariesByType(@PathVariable String dictType) {
        List<FieldDictionary> fieldDictionaries = fieldDictionaryService.getFieldDictionariesByType(dictType);
        return ResponseEntity.ok(fieldDictionaries);
    }

    /**
     * 根据字典类型查询启用的字典项列表
     */
    @GetMapping("/type/{dictType}/enabled")
    public ResponseEntity<List<FieldDictionary>> getEnabledFieldDictionariesByType(@PathVariable String dictType) {
        List<FieldDictionary> fieldDictionaries = fieldDictionaryService.getEnabledFieldDictionariesByType(dictType);
        return ResponseEntity.ok(fieldDictionaries);
    }

    /**
     * 根据父级字典项ID查询子字典项列表
     */
    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<FieldDictionary>> getChildFieldDictionaries(@PathVariable Long parentId) {
        List<FieldDictionary> fieldDictionaries = fieldDictionaryService.getChildFieldDictionaries(parentId);
        return ResponseEntity.ok(fieldDictionaries);
    }

    /**
     * 启用字典项
     */
    @PutMapping("/{id}/enable")
    public ResponseEntity<FieldDictionary> enableFieldDictionary(@PathVariable Long id) {
        FieldDictionary enabledDictionary = fieldDictionaryService.enableFieldDictionary(id);
        if (enabledDictionary != null) {
            return ResponseEntity.ok(enabledDictionary);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * 禁用字典项
     */
    @PutMapping("/{id}/disable")
    public ResponseEntity<FieldDictionary> disableFieldDictionary(@PathVariable Long id) {
        FieldDictionary disabledDictionary = fieldDictionaryService.disableFieldDictionary(id);
        if (disabledDictionary != null) {
            return ResponseEntity.ok(disabledDictionary);
        }
        return ResponseEntity.notFound().build();
    }

}