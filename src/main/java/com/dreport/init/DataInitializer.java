package com.dreport.init;

import com.dreport.entity.*;
import com.dreport.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

/**
 * 数据初始化类
 * 用于初始化角色、表格模板、任务和历史数据
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrganizationRepository organizationRepository;

    @Autowired
    private ReportTemplateRepository reportTemplateRepository;

    @Autowired
    private TaskTemplateRepository taskTemplateRepository;

    @Autowired
    private TaskInstanceRepository taskInstanceRepository;

    @Autowired
    private ReportDataRepository reportDataRepository;

    @Override
    public void run(String... args) throws Exception {
        // 初始化机构数据
        initOrganizations();
        
        // 初始化用户数据（包含不同角色）
        initUsers();
        
        // 初始化报表模板
        initReportTemplates();
        
        // 初始化任务模板
        initTaskTemplates();
        
        // 初始化任务实例
        initTaskInstances();
        
        // 初始化填报数据
        initReportData();
    }

    /**
     * 初始化机构数据
     */
    private void initOrganizations() {
        if (organizationRepository.count() == 0) {
            // 创建省级机构
            Organization province = new Organization();
            province.setName("广东省卫生健康委员会");
            province.setCode("GD001");
            province.setType(1);
            province.setParentId(0L);
            province.setPath("/1");
            province.setStatus(1);
            province.setCreateTime(new Date());
            province.setUpdateTime(new Date());
            organizationRepository.save(province);

            // 创建市级机构
            Organization city = new Organization();
            city.setName("广州市卫生健康委员会");
            city.setCode("GZ001");
            city.setType(2);
            city.setParentId(province.getId());
            city.setPath("/1/2");
            city.setStatus(1);
            city.setCreateTime(new Date());
            city.setUpdateTime(new Date());
            organizationRepository.save(city);

            // 创建区级机构
            Organization district = new Organization();
            district.setName("天河区卫生健康局");
            district.setCode("TH001");
            district.setType(3);
            district.setParentId(city.getId());
            district.setPath("/1/2/3");
            district.setStatus(1);
            district.setCreateTime(new Date());
            district.setUpdateTime(new Date());
            organizationRepository.save(district);

            // 创建医院
            Organization hospital = new Organization();
            hospital.setName("天河区人民医院");
            hospital.setCode("THH001");
            hospital.setType(4);
            hospital.setParentId(district.getId());
            hospital.setPath("/1/2/3/4");
            hospital.setStatus(1);
            hospital.setCreateTime(new Date());
            hospital.setUpdateTime(new Date());
            organizationRepository.save(hospital);

            System.out.println("机构数据初始化完成");
        }
    }

    /**
     * 初始化用户数据（包含不同角色）
     */
    private void initUsers() {
        if (userRepository.count() == 0) {
            List<Organization> organizations = organizationRepository.findAll();
            Organization province = organizations.get(0);
            Organization city = organizations.get(1);
            Organization district = organizations.get(2);
            Organization hospital = organizations.get(3);

            // 创建超级管理员
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setRealName("系统管理员");
            admin.setOrganizationId(province.getId());
            admin.setOrganizationName(province.getName());
            admin.setRoleType(1); // 1-管理员
            admin.setPhone("13800138000");
            admin.setEmail("admin@example.com");
            admin.setStatus(1);
            admin.setCreateTime(new Date());
            admin.setUpdateTime(new Date());
            userRepository.save(admin);

            // 创建上级机构数据汇总查看员
            User reviewer = new User();
            reviewer.setUsername("reviewer");
            reviewer.setPassword("reviewer123");
            reviewer.setRealName("数据审核员");
            reviewer.setOrganizationId(city.getId());
            reviewer.setOrganizationName(city.getName());
            reviewer.setRoleType(3); // 3-审核人
            reviewer.setPhone("13800138001");
            reviewer.setEmail("reviewer@example.com");
            reviewer.setStatus(1);
            reviewer.setCreateTime(new Date());
            reviewer.setUpdateTime(new Date());
            userRepository.save(reviewer);

            // 创建下层机构数据填报员
            User reporter = new User();
            reporter.setUsername("reporter");
            reporter.setPassword("reporter123");
            reporter.setRealName("数据填报员");
            reporter.setOrganizationId(hospital.getId());
            reporter.setOrganizationName(hospital.getName());
            reporter.setRoleType(2); // 2-填报人
            reporter.setPhone("13800138002");
            reporter.setEmail("reporter@example.com");
            reporter.setStatus(1);
            reporter.setCreateTime(new Date());
            reporter.setUpdateTime(new Date());
            userRepository.save(reporter);

            System.out.println("用户数据初始化完成");
        }
    }

    /**
     * 初始化报表模板
     */
    private void initReportTemplates() {
        if (reportTemplateRepository.count() == 0) {
            // 创建简单的表单模板
            ReportTemplate template = new ReportTemplate();
            template.setTemplateName("医疗机构月度运营报表");
            template.setTemplateCode("REPORT001");
            template.setTemplateType("FORM");
            template.setHeaderStructure("[{\"name\":\"基本信息\",\"children\":[{\"name\":\"机构名称\",\"field\":\"orgName\"},{\"name\":\"填报月份\",\"field\":\"reportMonth\"}]}]");
            template.setFieldConfig("[{\"field\":\"orgName\",\"label\":\"机构名称\",\"type\":\"text\"},{\"field\":\"reportMonth\",\"label\":\"填报月份\",\"type\":\"date\"},{\"field\":\"patientCount\",\"label\":\"门诊量\",\"type\":\"number\"},{\"field\":\"inpatientCount\",\"label\":\"住院量\",\"type\":\"number\"},{\"field\":\"operationCount\",\"label\":\"手术量\",\"type\":\"number\"}]");
            template.setDescription("医疗机构月度运营数据报表");
            template.setVersion("1.0");
            template.setStatus(1);
            template.setCreateUserId(1L);
            template.setCreateTime(new Date());
            template.setUpdateTime(new Date());
            template.setIsDeleted(0);
            reportTemplateRepository.save(template);

            System.out.println("报表模板初始化完成");
        }
    }

    /**
     * 初始化任务模板
     */
    private void initTaskTemplates() {
        if (taskTemplateRepository.count() == 0) {
            // 获取报表模板
            ReportTemplate template = reportTemplateRepository.findAll().get(0);

            // 创建月度任务模板
            TaskTemplate taskTemplate = new TaskTemplate();
            taskTemplate.setTaskName("月度运营报表任务");
            taskTemplate.setTaskCode("TASK001");
            taskTemplate.setTemplateId(template.getId());
            taskTemplate.setDescription("医疗机构月度运营数据报送任务");
            taskTemplate.setCycleType(1); // 1-每月
            taskTemplate.setCycleValue("15"); // 每月15日
            taskTemplate.setStatus(1);
            taskTemplate.setCreateUserId(1L);
            taskTemplate.setCreateTime(new Date());
            taskTemplate.setUpdateTime(new Date());
            taskTemplateRepository.save(taskTemplate);

            System.out.println("任务模板初始化完成");
        }
    }

    /**
     * 初始化任务实例
     */
    private void initTaskInstances() {
        if (taskInstanceRepository.count() == 0) {
            // 获取任务模板
            TaskTemplate taskTemplate = taskTemplateRepository.findAll().get(0);
            // 获取机构
            List<Organization> organizations = organizationRepository.findAll();
            Organization hospital = organizations.get(3);

            // 创建已完成状态的任务
            TaskInstance completedTask = new TaskInstance();
            completedTask.setTemplateId(taskTemplate.getId());
            completedTask.setTaskName("2025年10月运营报表");
            completedTask.setPeriod("202510");
            completedTask.setOrganizationId(hospital.getId());
            completedTask.setOrganizationName(hospital.getName());
            completedTask.setStatus(2); // 2-已完成
            completedTask.setStartTime(new Date(System.currentTimeMillis() - 60 * 24 * 60 * 60 * 1000L));
            completedTask.setEndTime(new Date(System.currentTimeMillis() - 30 * 24 * 60 * 60 * 1000L));
            completedTask.setReportUserId(3L);
            completedTask.setSubmitTime(new Date(System.currentTimeMillis() - 25 * 24 * 60 * 60 * 1000L));
            completedTask.setAuditUserId(2L);
            completedTask.setAuditTime(new Date(System.currentTimeMillis() - 20 * 24 * 60 * 60 * 1000L));
            completedTask.setAuditOpinion("审核通过");
            completedTask.setCreateTime(new Date());
            completedTask.setUpdateTime(new Date());
            taskInstanceRepository.save(completedTask);

            // 创建填报了一半取消的任务
            TaskInstance canceledTask = new TaskInstance();
            canceledTask.setTemplateId(taskTemplate.getId());
            canceledTask.setTaskName("2025年11月运营报表");
            canceledTask.setPeriod("202511");
            canceledTask.setOrganizationId(hospital.getId());
            canceledTask.setOrganizationName(hospital.getName());
            canceledTask.setStatus(4); // 4-已驳回
            canceledTask.setStartTime(new Date(System.currentTimeMillis() - 30 * 24 * 60 * 60 * 1000L));
            canceledTask.setEndTime(new Date(System.currentTimeMillis() - 15 * 24 * 60 * 60 * 1000L));
            canceledTask.setReportUserId(3L);
            canceledTask.setSubmitTime(new Date(System.currentTimeMillis() - 20 * 24 * 60 * 60 * 1000L));
            canceledTask.setAuditUserId(2L);
            canceledTask.setAuditTime(new Date(System.currentTimeMillis() - 18 * 24 * 60 * 60 * 1000L));
            canceledTask.setAuditOpinion("数据有误，重新填报");
            canceledTask.setCreateTime(new Date());
            canceledTask.setUpdateTime(new Date());
            taskInstanceRepository.save(canceledTask);

            // 创建下发未填报的任务
            TaskInstance pendingTask = new TaskInstance();
            pendingTask.setTemplateId(taskTemplate.getId());
            pendingTask.setTaskName("2025年12月运营报表");
            pendingTask.setPeriod("202512");
            pendingTask.setOrganizationId(hospital.getId());
            pendingTask.setOrganizationName(hospital.getName());
            pendingTask.setStatus(1); // 1-进行中
            pendingTask.setStartTime(new Date());
            pendingTask.setEndTime(new Date(System.currentTimeMillis() + 15 * 24 * 60 * 60 * 1000L));
            pendingTask.setCreateTime(new Date());
            pendingTask.setUpdateTime(new Date());
            taskInstanceRepository.save(pendingTask);

            // 创建刚刚初始化还未下发的任务
            TaskInstance newTask = new TaskInstance();
            newTask.setTemplateId(taskTemplate.getId());
            newTask.setTaskName("2026年1月运营报表");
            newTask.setPeriod("202601");
            newTask.setOrganizationId(hospital.getId());
            newTask.setOrganizationName(hospital.getName());
            newTask.setStatus(0); // 0-未开始
            newTask.setStartTime(new Date(System.currentTimeMillis() + 5 * 24 * 60 * 60 * 1000L));
            newTask.setEndTime(new Date(System.currentTimeMillis() + 20 * 24 * 60 * 60 * 1000L));
            newTask.setCreateTime(new Date());
            newTask.setUpdateTime(new Date());
            taskInstanceRepository.save(newTask);

            System.out.println("任务实例初始化完成");
        }
    }

    /**
     * 初始化填报数据
     */
    private void initReportData() {
        if (reportDataRepository.count() == 0) {
            // 获取已完成的任务实例
            TaskInstance completedTask = taskInstanceRepository.findAll().stream()
                    .filter(task -> task.getStatus() == 2)
                    .findFirst().orElse(null);

            if (completedTask != null) {
                // 创建已完成任务的填报数据
                ReportData reportData = new ReportData();
                reportData.setTaskInstanceId(completedTask.getId());
                reportData.setOrganizationId(completedTask.getOrganizationId());
                reportData.setReportData("{\"orgName\":\"天河区人民医院\",\"reportMonth\":\"2025-10\",\"patientCount\":15000,\"inpatientCount\":2000,\"operationCount\":500}");
                reportData.setAttachments("[]");
                reportData.setStatus(2); // 2-已审核通过
                reportData.setReportUserId(3L);
                reportData.setReportTime(new Date(System.currentTimeMillis() - 25 * 24 * 60 * 60 * 1000L));
                reportData.setUpdateTime(new Date(System.currentTimeMillis() - 20 * 24 * 60 * 60 * 1000L));
                reportDataRepository.save(reportData);
            }

            // 获取已驳回的任务实例
            TaskInstance canceledTask = taskInstanceRepository.findAll().stream()
                    .filter(task -> task.getStatus() == 4)
                    .findFirst().orElse(null);

            if (canceledTask != null) {
                // 创建已驳回任务的填报数据
                ReportData reportData = new ReportData();
                reportData.setTaskInstanceId(canceledTask.getId());
                reportData.setOrganizationId(canceledTask.getOrganizationId());
                reportData.setReportData("{\"orgName\":\"天河区人民医院\",\"reportMonth\":\"2025-11\",\"patientCount\":14000,\"inpatientCount\":1800,\"operationCount\":450}");
                reportData.setAttachments("[]");
                reportData.setStatus(3); // 3-已驳回
                reportData.setReportUserId(3L);
                reportData.setReportTime(new Date(System.currentTimeMillis() - 20 * 24 * 60 * 60 * 1000L));
                reportData.setUpdateTime(new Date(System.currentTimeMillis() - 18 * 24 * 60 * 60 * 1000L));
                reportDataRepository.save(reportData);
            }

            System.out.println("填报数据初始化完成");
        }
    }
}