package com.ruoyi.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.common.core.domain.entity.SysDept;

/**
 * 科室管理 数据层
 * 
 * @author ruoyi
 */
public interface SysDeptMapper
{
    /**
     * 查询科室管理数据
     * 
     * @param dept 科室信息
     * @return 科室信息集合
     */
    public List<SysDept> selectDeptList(SysDept dept);

    /**
     * 根据角色ID查询科室树信息
     * 
     * @param roleId 角色ID
     * @param deptCheckStrictly 科室树选择项是否关联显示
     * @return 选中科室列表
     */
    public List<Long> selectDeptListByRoleId(@Param("roleId") Long roleId, @Param("deptCheckStrictly") boolean deptCheckStrictly);

    /**
     * 根据科室ID查询信息
     * 
     * @param deptId 科室ID
     * @return 科室信息
     */
    public SysDept selectDeptById(Long deptId);

    /**
     * 根据ID查询所有子科室
     * 
     * @param deptId 科室ID
     * @return 科室列表
     */
    public List<SysDept> selectChildrenDeptById(Long deptId);

    /**
     * 根据ID查询所有子科室（正常状态）
     * 
     * @param deptId 科室ID
     * @return 子科室数
     */
    public int selectNormalChildrenDeptById(Long deptId);

    /**
     * 是否存在子节点
     * 
     * @param deptId 科室ID
     * @return 结果
     */
    public int hasChildByDeptId(Long deptId);

    /**
     * 查询科室是否存在用户
     * 
     * @param deptId 科室ID
     * @return 结果
     */
    public int checkDeptExistUser(Long deptId);

    /**
     * 校验科室名称是否唯一
     * 
     * @param deptName 科室名称
     * @param parentId 父科室ID
     * @return 结果
     */
    public SysDept checkDeptNameUnique(@Param("deptName") String deptName, @Param("parentId") Long parentId);

    /**
     * 新增科室信息
     * 
     * @param dept 科室信息
     * @return 结果
     */
    public int insertDept(SysDept dept);

    /**
     * 修改科室信息
     * 
     * @param dept 科室信息
     * @return 结果
     */
    public int updateDept(SysDept dept);

    /**
     * 修改所在科室正常状态
     * 
     * @param deptIds 科室ID组
     */
    public void updateDeptStatusNormal(Long[] deptIds);

    /**
     * 修改子元素关系
     * 
     * @param depts 子元素
     * @return 结果
     */
    public int updateDeptChildren(@Param("depts") List<SysDept> depts);

    /**
     * 删除科室管理信息
     * 
     * @param deptId 科室ID
     * @return 结果
     */
    public int deleteDeptById(Long deptId);
}
