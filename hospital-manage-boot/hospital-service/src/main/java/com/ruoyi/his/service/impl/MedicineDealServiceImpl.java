package com.ruoyi.his.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.his.domain.MedicineDeal;
import com.ruoyi.his.domain.pojo.MedicineDealPojo;
import com.ruoyi.his.mapper.MedicineDealMapper;
import com.ruoyi.his.service.IMedicineDealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 药物信息处理Service业务层处理
 * 
 * @author sunzx
 * @date 2022-03-28
 */
@Service
public class MedicineDealServiceImpl extends ServiceImpl<MedicineDealMapper, MedicineDealPojo> implements IMedicineDealService
{
    @Autowired
    private MedicineDealMapper medicineDealMapper;

    /**
     * 查询药物信息处理
     * 
     * @param id 药物信息处理主键
     * @return 药物信息处理
     */
    @Override
    public MedicineDeal selectMedicineDealById(Long id)
    {
        return medicineDealMapper.selectMedicineDealById(id);
    }

    /**
     * 查询药物信息处理列表
     * 
     * @param medicineDeal 药物信息处理
     * @return 药物信息处理
     */
    @Override
    public List<MedicineDeal> selectMedicineDealList(MedicineDeal medicineDeal)
    {
        return medicineDealMapper.selectMedicineDealList(medicineDeal);
    }

    /**
     * 新增药物信息处理
     * 
     * @param medicineDeal 药物信息处理
     * @return 结果
     */
    @Override
    public int insertMedicineDeal(MedicineDeal medicineDeal)
    {
        return medicineDealMapper.insertMedicineDeal(medicineDeal);
    }

    /**
     * 修改药物信息处理
     * 
     * @param medicineDeal 药物信息处理
     * @return 结果
     */
    @Override
    public int updateMedicineDeal(MedicineDeal medicineDeal)
    {
        return medicineDealMapper.updateMedicineDeal(medicineDeal);
    }

    /**
     * 批量删除药物信息处理
     * 
     * @param ids 需要删除的药物信息处理主键
     * @return 结果
     */
    @Override
    public int deleteMedicineDealByIds(Long[] ids)
    {
        return medicineDealMapper.deleteMedicineDealByIds(ids);
    }

    /**
     * 删除药物信息处理信息
     * 
     * @param id 药物信息处理主键
     * @return 结果
     */
    @Override
    public int deleteMedicineDealById(Long id)
    {
        return medicineDealMapper.deleteMedicineDealById(id);
    }
}
