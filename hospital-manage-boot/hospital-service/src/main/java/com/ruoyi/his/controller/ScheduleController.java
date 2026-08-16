package com.ruoyi.his.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.ListDataInfo;
import com.ruoyi.his.domain.Schedule;
import com.ruoyi.his.service.IScheduleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * 排班
 */
@RestController
@RequestMapping("/schedule/schedule")
public class ScheduleController extends BaseController {
    @Resource
    private IScheduleService scheduleService;

    /**
     * 排班
     *
     * @param schedule
     * @return
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody Schedule schedule) {
        LambdaQueryWrapper<Schedule> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Schedule::getDoctorId, schedule.getDoctorId());
        queryWrapper.eq(Schedule::getScheduleTime, schedule.getScheduleTime());
        if (scheduleService.getOne(queryWrapper) != null) {
            return error("已排班");
        }
        scheduleService.save(schedule);
        return success("排班成功");
    }

    /**
     * 查询排班列表
     * @return
     */
    @GetMapping("/list")
    public ListDataInfo list() {
        // 去重
        ArrayList<Schedule> scheduleArrayList = scheduleService.list().stream().collect(Collectors.collectingAndThen(Collectors.toCollection(() ->
                new TreeSet<>(Comparator.comparing(Schedule::getScheduleTime))), ArrayList::new));
        return getListTable(scheduleArrayList);
    }
}
