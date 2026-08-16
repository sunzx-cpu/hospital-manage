package com.ruoyi.his.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.his.domain.MedicineDeal;
import com.ruoyi.his.domain.pojo.MedicineDealPojo;
import com.ruoyi.his.service.IMedicineDealService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 药物信息处理Controller
 * 
 * @author sunzx
 * @date 2022-03-28
 */
@RestController
@RequestMapping("/medicineDeal/medicineDeal")
public class MedicineDealController extends BaseController
{
    @Autowired
    private IMedicineDealService medicineDealService;

    /**
     * 查询药物信息处理列表
     */
    //@PreAuthorize("@ss.hasPermi('medicineDeal:medicineDeal:list')")
    @GetMapping("/list")
    public TableDataInfo list(MedicineDeal medicineDeal)
    {
        startPage();
        List<MedicineDeal> list = medicineDealService.selectMedicineDealList(medicineDeal);
        return getDataTable(list);
    }

    /**
     * 导出药物信息处理列表
     */
    //@PreAuthorize("@ss.hasPermi('medicineDeal:medicineDeal:export')")
    @Log(title = "药物信息处理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MedicineDeal medicineDeal)
    {
        List<MedicineDeal> list = medicineDealService.selectMedicineDealList(medicineDeal);
        ExcelUtil<MedicineDeal> util = new ExcelUtil<MedicineDeal>(MedicineDeal.class);
        util.exportExcel(response, list, "药物信息处理数据");
    }

    /**
     * 获取药物信息处理详细信息
     */
    //@PreAuthorize("@ss.hasPermi('medicineDeal:medicineDeal:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(medicineDealService.selectMedicineDealById(id));
    }

    /**
     * 新增药物信息处理
     */
    //@PreAuthorize("@ss.hasPermi('medicineDeal:medicineDeal:add')")
    @Log(title = "药物信息处理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MedicineDeal medicineDeal)
    {
        LambdaQueryWrapper<MedicineDealPojo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MedicineDealPojo::getOriginId, medicineDeal.getOriginId());
        queryWrapper.eq(MedicineDealPojo::getRegisteredId, medicineDeal.getRegisteredId());
        MedicineDealPojo deal = medicineDealService.getOne(queryWrapper);
        if (deal != null) {
            int total = Integer.parseInt(deal.getAmount()) + Integer.parseInt(medicineDeal.getAmount());
            deal.setAmount(String.valueOf(total));
            deal.setNotes(String.valueOf(total * Integer.parseInt(medicineDeal.getUnitPrice())));
            BeanUtils.copyProperties(deal, medicineDeal);
            return toAjax(medicineDealService.updateMedicineDeal(medicineDeal));
        }
        medicineDeal.setId(null);
        return toAjax(medicineDealService.insertMedicineDeal(medicineDeal));
    }

    /**
     * 修改药物信息处理
     */
    //@PreAuthorize("@ss.hasPermi('medicineDeal:medicineDeal:edit')")
    @Log(title = "药物信息处理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MedicineDeal medicineDeal)
    {
        return toAjax(medicineDealService.updateMedicineDeal(medicineDeal));
    }

    /**
     * 删除药物信息处理
     */
    //@PreAuthorize("@ss.hasPermi('medicineDeal:medicineDeal:remove')")
    @Log(title = "药物信息处理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(medicineDealService.deleteMedicineDealByIds(ids));
    }
}
