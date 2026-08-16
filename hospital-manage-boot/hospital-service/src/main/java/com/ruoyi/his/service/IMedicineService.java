package com.ruoyi.his.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.his.domain.Medicine;

import java.util.List;

/**
 * 药物信息Service接口
 * 
 * @author sunzx
 * @date 2022-03-24
 */
public interface IMedicineService extends IService<Medicine>
{
    /**
     * 查询药物信息
     * 
     * @param id 药物信息主键
     * @return 药物信息
     */
    public Medicine selectMedicineById(Long id);

    /**
     * 查询药物信息列表
     * 
     * @param medicine 药物信息
     * @return 药物信息集合
     */
    public List<Medicine> selectMedicineList(Medicine medicine);

    /**
     * 新增药物信息
     * 
     * @param medicine 药物信息
     * @return 结果
     */
    public int insertMedicine(Medicine medicine);

    /**
     * 修改药物信息
     * 
     * @param medicine 药物信息
     * @return 结果
     */
    public int updateMedicine(Medicine medicine);

    /**
     * 批量删除药物信息
     * 
     * @param ids 需要删除的药物信息主键集合
     * @return 结果
     */
    public int deleteMedicineByIds(Long[] ids);

    /**
     * 删除药物信息信息
     * 
     * @param id 药物信息主键
     * @return 结果
     */
    public int deleteMedicineById(Long id);
}
