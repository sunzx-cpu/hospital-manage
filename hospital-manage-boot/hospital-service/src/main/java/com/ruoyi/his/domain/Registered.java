package com.ruoyi.his.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 挂号信息对象 his_registered
 *
 * @author sunzx
 * @date 2022-03-24
 */
@TableName("his_registered")
public class Registered {
    /**
     * 挂号单号
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 患者ID
     */
    @Excel(name = "患者ID")
    private Long patientId;

    /**
     * 医生ID
     */
    @Excel(name = "医生ID")
    private Long doctorId;

    /**
     * 挂号费用
     */
    @Excel(name = "挂号费用")
    private String registerPrice;

    /**
     * 病因
     */
    @Excel(name = "病因")
    private String pathogen;

    /**
     * 挂号时间
     */
    @Excel(name = "挂号时间")
    private String registeredTime;

    /**
     * 药物
     */
    @Excel(name = "药物")
    private String medicine;

    /**
     * 逻辑删除[2-是，0-否]
     */
    private String delFlag;

    /**
     * 总费用
     */
    @Excel(name = "总费用")
    private String totalAmount;

    /**
     * 检查项
     */
    @Excel(name = "检查项")
    private String checkItem;

    /**
     * 挂号状态
     */
    @Excel(name = "挂号状态")
    private String registeredStatus;

    /**
     * 缴费状态
     */
    @Excel(name = "缴费状态")
    private String payStatus;

    /**
     * 诊断意见
     */
    @Excel(name = "诊断意见")
    private String diagnosis;

    /**
     * 患者姓名
     */
    @TableField(exist = false)
    private String patientName;

    /**
     * 医生姓名
     */
    @TableField(exist = false)
    @Excel(name = "医生姓名")
    private String doctorName;

    /**
     * 患者性别
     */
    @TableField(exist = false)
    @Excel(name = "患者性别")
    private String patientSex;

    /**
     * 联系方式
     */
    @TableField(exist = false)
    @Excel(name = "联系方式")
    private String patientPhone;

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getRegisteredStatus() {
        return registeredStatus;
    }

    public void setRegisteredStatus(String registeredStatus) {
        this.registeredStatus = registeredStatus;
    }

    public String getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getCheckItem() {
        return checkItem;
    }

    public void setCheckItem(String checkItem) {
        this.checkItem = checkItem;
    }

    public String getPatientPhone() {
        return patientPhone;
    }

    public void setPatientPhone(String patientPhone) {
        this.patientPhone = patientPhone;
    }

    public String getPatientSex() {
        return patientSex;
    }

    public void setPatientSex(String patientSex) {
        this.patientSex = patientSex;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getRegisteredTime() {
        return registeredTime;
    }

    public void setRegisteredTime(String registeredTime) {
        this.registeredTime = registeredTime;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setRegisterPrice(String registerPrice) {
        this.registerPrice = registerPrice;
    }

    public String getRegisterPrice() {
        return registerPrice;
    }

    public void setPathogen(String pathogen) {
        this.pathogen = pathogen;
    }

    public String getPathogen() {
        return pathogen;
    }

    public void setMedicine(String medicine) {
        this.medicine = medicine;
    }

    public String getMedicine() {
        return medicine;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("patientId", getPatientId())
                .append("doctorId", getDoctorId())
                .append("registerPrice", getRegisterPrice())
                .append("pathogen", getPathogen())
                .append("medicine", getMedicine())
                .append("delFlag", getDelFlag())
                .toString();
    }
}
