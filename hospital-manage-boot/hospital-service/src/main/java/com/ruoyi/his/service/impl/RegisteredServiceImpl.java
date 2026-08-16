package com.ruoyi.his.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.his.domain.Registered;
import com.ruoyi.his.mapper.RegisteredMapper;
import com.ruoyi.his.service.IRegisteredService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 挂号信息Service业务层处理
 * 
 * @author sunzx
 * @date 2022-03-24
 */
@Service
public class RegisteredServiceImpl extends ServiceImpl<RegisteredMapper, Registered> implements IRegisteredService
{
    @Resource
    private RegisteredMapper registeredMapper;
    @Resource
    private ISysUserService sysUserService;

    /**
     * 查询挂号信息
     * 
     * @param id 挂号信息主键
     * @return 挂号信息
     */
    @Override
    public Registered selectRegisteredById(Long id)
    {
        return registeredMapper.selectRegisteredById(id);
    }

    /**
     * 查询挂号信息列表
     * 
     * @param registered 挂号信息
     * @return 挂号信息
     */
    @Override
    public List<Registered> selectRegisteredList(Registered registered)
    {
        List<Registered> registeredList = registeredMapper.selectRegisteredList(registered);
        registeredList.stream().forEach(entity -> {
            String dockerName = sysUserService.selectUserById(entity.getDoctorId()).getNickName();
            String patientName = sysUserService.selectUserById(entity.getPatientId()).getNickName();
            String patientSex = sysUserService.selectUserById(entity.getPatientId()).getSex() == "0" ? "男" : "女";
            String patientPhone = sysUserService.selectUserById(entity.getPatientId()).getPhonenumber();
            entity.setDoctorName(dockerName);
            entity.setPatientName(patientName);
            entity.setPatientSex(patientSex);
            entity.setPatientPhone(patientPhone);
        });
        return registeredList;
    }

    /**
     * 新增挂号信息
     * 
     * @param registered 挂号信息
     * @return 结果
     */
    @Override
    public int insertRegistered(Registered registered)
    {
        return registeredMapper.insertRegistered(registered);
    }

    /**
     * 修改挂号信息
     * 
     * @param registered 挂号信息
     * @return 结果
     */
    @Override
    public int updateRegistered(Registered registered)
    {
        return registeredMapper.updateRegistered(registered);
    }

    /**
     * 批量删除挂号信息
     * 
     * @param ids 需要删除的挂号信息主键
     * @return 结果
     */
    @Override
    public int deleteRegisteredByIds(Long[] ids)
    {
        return registeredMapper.deleteRegisteredByIds(ids);
    }

    /**
     * 删除挂号信息信息
     * 
     * @param id 挂号信息主键
     * @return 结果
     */
    @Override
    public int deleteRegisteredById(Long id)
    {
        return registeredMapper.deleteRegisteredById(id);
    }

    @Override
    public List<Map<String, Object>> registerPeopleStatistics() {
        return registeredMapper.registerPeopleStatistics();
    }

    @Override
    public List<Map<String, Object>> deptPeopleStatistics() {
        return registeredMapper.deptPeopleStatistics();
    }

    @Override
    public List<Map<String, Object>> patientSexStatistics() {
        return registeredMapper.patientSexStatistics();
    }
}
