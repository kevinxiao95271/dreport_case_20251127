package com.dreport.repository;

import com.dreport.entity.FieldDictionary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FieldDictionaryRepository extends JpaRepository<FieldDictionary, Long> {

    /**
     * 根据字典类型查询字典项列表
     */
    List<FieldDictionary> findByDictType(String dictType);

    /**
     * 根据字典类型和状态查询字典项列表
     */
    List<FieldDictionary> findByDictTypeAndStatus(String dictType, Integer status);

    /**
     * 根据父级字典项ID查询子字典项列表
     */
    List<FieldDictionary> findByParentId(Long parentId);

    /**
     * 根据字典类型和字典项编码查询字典项
     */
    FieldDictionary findByDictTypeAndItemCode(String dictType, String itemCode);

    /**
     * 根据版本号查询字典项列表
     */
    List<FieldDictionary> findByVersion(String version);

}