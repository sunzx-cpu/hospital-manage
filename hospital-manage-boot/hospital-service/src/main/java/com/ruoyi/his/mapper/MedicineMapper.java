package com.ruoyi.his.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.his.domain.Medicine;

import java.util.List;

/**
 * 药物信息Mapper接口
 * 
 * @author sunzx
 * @date 2022-03-24
 */
public interface MedicineMapper extends BaseMapper<Medicine>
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
     * 删除药物信息
     * 
     * @param id 药物信息主键
     * @return 结果
     */
    public int deleteMedicineById(Long id);

    /**
     * 批量删除药物信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMedicineByIds(Long[] ids);
}
