package com.sdau.demos.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sdau.demos.common.R;
import com.sdau.demos.mapper.VolunteerMapper;
import com.sdau.demos.pojo.Volunteer;
import com.sdau.demos.service.VolunteerService;
import com.sdau.demos.pojo.PageBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@Slf4j
@RequestMapping("/volunteer")
public class VolunteerController {

    @Autowired
    private VolunteerService volunteerService;

    @GetMapping("/volunteer/list")
    public  R<List<Volunteer>> listByRank(Integer mark,
                                 String schoolName, String majorName, @RequestParam(required = false) List<String> subjects,
                                 Integer pageNum, Integer pageSize) {

        PageBean pageBean =   volunteerService.listByRank(mark,schoolName,majorName,subjects,pageNum,pageSize);

        return R.success(pageBean.getRecords(), pageBean.getTotal(),volunteerService.getAvgRank(mark));
    }
}
