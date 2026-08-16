package com.ruoyi.his.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.his.domain.MedicineDeal;
import com.ruoyi.his.domain.pojo.MedicineDealPojo;

import java.util.List;

/**
 * 药物信息处理Service接口
 * 
 * @author sunzx
 * @date 2022-03-28
 */
public interface IMedicineDealService extends IService<MedicineDealPojo>
{
    /**
     * 查询药物信息处理
     * 
     * @param id 药物信息处理主键
     * @return 药物信息处理
     */
    public MedicineDeal selectMedicineDealById(Long id);

    /**
     * 查询药物信息处理列表
     * 
     * @param medicineDeal 药物信息处理
     * @return 药物信息处理集合
     */
    public List<MedicineDeal> selectMedicineDealList(MedicineDeal medicineDeal);

    /**
     * 新增药物信息处理
     * 
     * @param medicineDeal 药物信息处理
     * @return 结果
     */
    public int insertMedicineDeal(MedicineDeal medicineDeal);

    /**
     * 修改药物信息处理
     * 
     * @param medicineDeal 药物信息处理
     * @return 结果
     */
    public int updateMedicineDeal(MedicineDeal medicineDeal);

    /**
     * 批量删除药物信息处理
     * 
     * @param ids 需要删除的药物信息处理主键集合
     * @return 结果
     */
    public int deleteMedicineDealByIds(Long[] ids);

    /**
     * 删除药物信息处理信息
     * 
     * @param id 药物信息处理主键
     * @return 结果
     */
    public int deleteMedicineDealById(Long id);
}
