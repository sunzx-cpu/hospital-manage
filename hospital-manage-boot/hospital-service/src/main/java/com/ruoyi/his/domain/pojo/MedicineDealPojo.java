package com.ruoyi.his.domain.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ruoyi.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 药物信息处理对象 his_medicine_deal
 *
 * @author sunzx
 * @date 2022-03-28
 */
@TableName("his_medicine_deal")
public class MedicineDealPojo {
    /**
     * 编号
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 原id
     */
    private Long originId;

    /**
     * 名称
     */
    @Excel(name = "名称")
    private String name;

    /**
     * 剩余数量
     */
    @Excel(name = "剩余数量")
    private String amount;

    /**
     * 小计
     */
    @Excel(name = "小计")
    private String notes;

    /**
     * 单价
     */
    @Excel(name = "单价")
    private String unitPrice;

    /**
     * 挂号单ID
     */
    private Long registeredId;

    public Long getOriginId() {
        return originId;
    }

    public void setOriginId(Long originId) {
        this.originId = originId;
    }

    public Long getRegisteredId() {
        return registeredId;
    }

    public void setRegisteredId(Long registeredId) {
        this.registeredId = registeredId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getAmount() {
        return amount;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getNotes() {
        return notes;
    }

    public void setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getUnitPrice() {
        return unitPrice;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("name", getName())
                .append("amount", getAmount())
                .append("notes", getNotes())
                .append("unitPrice", getUnitPrice())
                .toString();
    }
}
