package com.dreport.service;

import com.dreport.entity.FieldDictionary;
import com.dreport.repository.FieldDictionaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 字段字典服务类
 * 实现字段字典的业务逻辑，包括字典项的管理、查询、版本控制等功能
 */
@Service
public class FieldDictionaryService {

    @Autowired
    private FieldDictionaryRepository fieldDictionaryRepository;

    /**
     * 创建字段字典项
     */
    public FieldDictionary createFieldDictionary(FieldDictionary fieldDictionary) {
        fieldDictionary.setCreateTime(new Date());
        fieldDictionary.setUpdateTime(new Date());
        return fieldDictionaryRepository.save(fieldDictionary);
    }

    /**
     * 批量创建字段字典项
     */
    public List<FieldDictionary> batchCreateFieldDictionaries(List<FieldDictionary> fieldDictionaries) {
        for (FieldDictionary fieldDictionary : fieldDictionaries) {
            fieldDictionary.setCreateTime(new Date());
            fieldDictionary.setUpdateTime(new Date());
        }
        return fieldDictionaryRepository.saveAll(fieldDictionaries);
    }

    /**
     * 更新字段字典项
     */
    public FieldDictionary updateFieldDictionary(FieldDictionary fieldDictionary) {
        fieldDictionary.setUpdateTime(new Date());
        return fieldDictionaryRepository.save(fieldDictionary);
    }

    /**
     * 根据ID查询字段字典项
     */
    public Optional<FieldDictionary> getFieldDictionaryById(Long id) {
        return fieldDictionaryRepository.findById(id);
    }

    /**
     * 根据字典类型查询字典项列表
     */
    public List<FieldDictionary> getFieldDictionariesByType(String dictType) {
        return fieldDictionaryRepository.findByDictType(dictType);
    }

    /**
     * 根据字典类型和状态查询字典项列表
     */
    public List<FieldDictionary> getEnabledFieldDictionariesByType(String dictType) {
        return fieldDictionaryRepository.findByDictTypeAndStatus(dictType, 1);
    }

    /**
     * 根据父级字典项ID查询子字典项列表
     */
    public List<FieldDictionary> getChildFieldDictionaries(Long parentId) {
        return fieldDictionaryRepository.findByParentId(parentId);
    }

    /**
     * 启用字典项
     */
    public FieldDictionary enableFieldDictionary(Long id) {
        Optional<FieldDictionary> fieldDictionaryOptional = fieldDictionaryRepository.findById(id);
        if (fieldDictionaryOptional.isPresent()) {
            FieldDictionary fieldDictionary = fieldDictionaryOptional.get();
            fieldDictionary.setStatus(1);
            fieldDictionary.setUpdateTime(new Date());
            return fieldDictionaryRepository.save(fieldDictionary);
        }
        return null;
    }

    /**
     * 禁用字典项
     */
    public FieldDictionary disableFieldDictionary(Long id) {
        Optional<FieldDictionary> fieldDictionaryOptional = fieldDictionaryRepository.findById(id);
        if (fieldDictionaryOptional.isPresent()) {
            FieldDictionary fieldDictionary = fieldDictionaryOptional.get();
            fieldDictionary.setStatus(0);
            fieldDictionary.setUpdateTime(new Date());
            return fieldDictionaryRepository.save(fieldDictionary);
        }
        return null;
    }

    /**
     * 根据字典类型和字典项编码查询字典项
     */
    public FieldDictionary getFieldDictionaryByTypeAndCode(String dictType, String itemCode) {
        return fieldDictionaryRepository.findByDictTypeAndItemCode(dictType, itemCode);
    }

    /**
     * 根据版本号查询字典项列表
     */
    public List<FieldDictionary> getFieldDictionariesByVersion(String version) {
        return fieldDictionaryRepository.findByVersion(version);
    }

}