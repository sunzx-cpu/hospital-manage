package com.ruoyi.his.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.ListDataInfo;
import com.ruoyi.his.domain.NumberSource;
import com.ruoyi.his.service.INumberSourceService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 号源
 */
@RestController
@RequestMapping("/numberSource/numberSource")
public class NumberSourceController extends BaseController {
    @Resource
    private INumberSourceService numberSourceService;

    /**
     * 添加号源
     * @param numberSource
     * @return
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody NumberSource numberSource) {
        numberSourceService.save(numberSource);
        return success("排号成功");
    }

    /**
     * 号源列表
     * @param doctorId
     * @return
     */
    @GetMapping("/list")
        public ListDataInfo list(@RequestParam(value = "doctorId") Long doctorId) {
        LambdaQueryWrapper<NumberSource> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(NumberSource::getDoctorId, doctorId);
        return getListTable(numberSourceService.list(queryWrapper));
    }
}
