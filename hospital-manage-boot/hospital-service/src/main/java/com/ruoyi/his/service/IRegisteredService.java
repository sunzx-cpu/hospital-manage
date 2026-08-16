package com.ruoyi.his.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.his.domain.Registered;

import java.util.List;
import java.util.Map;

/**
 * 挂号信息Service接口
 * 
 * @author sunzx
 * @date 2022-03-24
 */
public interface IRegisteredService extends IService<Registered>
{
    /**
     * 查询挂号信息
     * 
     * @param id 挂号信息主键
     * @return 挂号信息
     */
    public Registered selectRegisteredById(Long id);

    /**
     * 查询挂号信息列表
     * 
     * @param registered 挂号信息
     * @return 挂号信息集合
     */
    public List<Registered> selectRegisteredList(Registered registered);

    /**
     * 新增挂号信息
     * 
     * @param registered 挂号信息
     * @return 结果
     */
    public int insertRegistered(Registered registered);

    /**
     * 修改挂号信息
     * 
     * @param registered 挂号信息
     * @return 结果
     */
    public int updateRegistered(Registered registered);

    /**
     * 批量删除挂号信息
     * 
     * @param ids 需要删除的挂号信息主键集合
     * @return 结果
     */
    public int deleteRegisteredByIds(Long[] ids);

    /**
     * 删除挂号信息信息
     * 
     * @param id 挂号信息主键
     * @return 结果
     */
    public int deleteRegisteredById(Long id);

    /**
     * 统计挂号人数
     * @return
     */
    List<Map<String, Object>> registerPeopleStatistics();

    List<Map<String, Object>> deptPeopleStatistics();

    List<Map<String, Object>> patientSexStatistics();
}
