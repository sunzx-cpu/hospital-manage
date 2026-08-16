package com.ruoyi.his.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.his.domain.Registered;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 挂号信息Mapper接口
 * 
 * @author sunzx
 * @date 2022-03-24
 */
public interface RegisteredMapper extends BaseMapper<Registered>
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
     * 删除挂号信息
     * 
     * @param id 挂号信息主键
     * @return 结果
     */
    public int deleteRegisteredById(Long id);

    /**
     * 批量删除挂号信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRegisteredByIds(Long[] ids);

    @Select("SELECT\n" +
            "\tDATE_FORMAT( a.registered_time, '%m-%d' ) days,\n" +
            "\tcount(*) count \n" +
            "FROM\n" +
            "\t( SELECT * FROM his_registered WHERE DATE_SUB( CURDATE( ), INTERVAL 20 DAY ) <= date( registered_time ) ) AS a \n" +
            "GROUP BY\n" +
            "\tdays")
    List<Map<String, Object>> registerPeopleStatistics();

    @Select("SELECT\n" +
            "\td.dept_name AS deptName,\n" +
            "\tcount( 1 ) AS count \n" +
            "FROM\n" +
            "\t( SELECT DISTINCT r.patient_id, u.dept_id FROM his_registered r LEFT JOIN sys_user u ON r.doctor_id = u.user_id ) a\n" +
            "\tLEFT JOIN sys_dept d ON a.dept_id = d.dept_id \n" +
            "GROUP BY\n" +
            "\td.dept_name")
    List<Map<String, Object>> deptPeopleStatistics();

    @Select("SELECT\n" +
            "IF\n" +
            "\t( sex = 0, '男', '女' ) AS name,\n" +
            "\tCOUNT( 1 ) AS value \n" +
            "FROM\n" +
            "\tsys_user \n" +
            "WHERE\n" +
            "\tISNULL( dept_id ) \n" +
            "\tAND user_id != 1 \n" +
            "GROUP BY\n" +
            "\tsex")
    List<Map<String, Object>> patientSexStatistics();
}
