package com.ruoyi.his.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.his.domain.Medicine;
import com.ruoyi.his.mapper.MedicineMapper;
import com.ruoyi.his.service.IMedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 药物信息Service业务层处理
 * 
 * @author sunzx
 * @date 2022-03-24
 */
@Service
public class MedicineServiceImpl extends ServiceImpl<MedicineMapper, Medicine> implements IMedicineService
{
    @Autowired
    private MedicineMapper medicineMapper;

    /**
     * 查询药物信息
     * 
     * @param id 药物信息主键
     * @return 药物信息
     */
    @Override
    public Medicine selectMedicineById(Long id)
    {
        return medicineMapper.selectMedicineById(id);
    }

    /**
     * 查询药物信息列表
     * 
     * @param medicine 药物信息
     * @return 药物信息
     */
    @Override
    public List<Medicine> selectMedicineList(Medicine medicine)
    {
        return medicineMapper.selectMedicineList(medicine);
    }

    /**
     * 新增药物信息
     * 
     * @param medicine 药物信息
     * @return 结果
     */
    @Override
    public int insertMedicine(Medicine medicine)
    {
        return medicineMapper.insertMedicine(medicine);
    }

    /**
     * 修改药物信息
     * 
     * @param medicine 药物信息
     * @return 结果
     */
    @Override
    public int updateMedicine(Medicine medicine)
    {
        return medicineMapper.updateMedicine(medicine);
    }

    /**
     * 批量删除药物信息
     * 
     * @param ids 需要删除的药物信息主键
     * @return 结果
     */
    @Override
    public int deleteMedicineByIds(Long[] ids)
    {
        return medicineMapper.deleteMedicineByIds(ids);
    }

    /**
     * 删除药物信息信息
     * 
     * @param id 药物信息主键
     * @return 结果
     */
    @Override
    public int deleteMedicineById(Long id)
    {
        return medicineMapper.deleteMedicineById(id);
    }
}
