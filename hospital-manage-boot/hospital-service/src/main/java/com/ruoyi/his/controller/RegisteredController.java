package com.ruoyi.his.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.his.domain.NumberSource;
import com.ruoyi.his.domain.Registered;
import com.ruoyi.his.service.INumberSourceService;
import com.ruoyi.his.service.IRegisteredService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 挂号信息Controller
 * 
 * @author sunzx
 * @date 2022-03-24
 */
@RestController
@RequestMapping("/registered/registered")
public class RegisteredController extends BaseController
{
    @Autowired
    private IRegisteredService registeredService;
    @Resource
    private INumberSourceService numberSourceService;

    /**
     * 查询挂号信息列表
     */
    //@PreAuthorize("@ss.hasPermi('registered:registered:list')")
    @GetMapping("/list")
    public TableDataInfo list(Registered registered)
    {
        startPage();
        List<Registered> list = registeredService.selectRegisteredList(registered);
        return getDataTable(list);
    }

    /**
     * 导出挂号信息列表
     */
    //@PreAuthorize("@ss.hasPermi('registered:registered:export')")
    @Log(title = "挂号信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Registered registered)
    {
        List<Registered> list = registeredService.selectRegisteredList(registered);
        ExcelUtil<Registered> util = new ExcelUtil<Registered>(Registered.class);
        util.exportExcel(response, list, "挂号信息数据");
    }

    /**
     * 获取挂号信息详细信息
     */
    //@PreAuthorize("@ss.hasPermi('registered:registered:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(registeredService.selectRegisteredById(id));
    }

    /**
     * 新增挂号信息
     */
    //@PreAuthorize("@ss.hasPermi('registered:registered:add')")
    @Log(title = "挂号信息", businessType = BusinessType.INSERT)
    @PostMapping
    @Transactional
    public AjaxResult add(@RequestBody Registered registered)
    {
        registeredService.insertRegistered(registered);
        // 减号源
        String[] split = registered.getRegisteredTime().split(" ")[1].split("-");
        String startTime = split[0];
        String endTime = split[1];
        LambdaQueryWrapper<NumberSource> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(NumberSource::getDoctorId, registered.getDoctorId());
        queryWrapper.eq(NumberSource::getStartTime, startTime);
        queryWrapper.eq(NumberSource::getEndTime, endTime);
        NumberSource numberSource = numberSourceService.getOne(queryWrapper);
        numberSource.setNumber(String.valueOf(Integer.parseInt(numberSource.getNumber()) - 1));
        return toAjax(numberSourceService.updateById(numberSource));
    }

    /**
     * 修改挂号信息
     */
    //@PreAuthorize("@ss.hasPermi('registered:registered:edit')")
    @Log(title = "挂号信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Registered registered)
    {
        return toAjax(registeredService.updateRegistered(registered));
    }

    /**
     * 删除挂号信息
     */
    //@PreAuthorize("@ss.hasPermi('registered:registered:remove')")
    @Log(title = "挂号信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(registeredService.deleteRegisteredByIds(ids));
    }
}
