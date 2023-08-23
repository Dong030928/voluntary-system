package com.sdau.demos.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sdau.demos.commmon.R;
import com.sdau.demos.pojo.Volunteer;
import com.sdau.demos.service.VolunteerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("/volunteer")
public class VolunteerController {

    @Autowired
    private VolunteerService volunteerService;

    /**
     * mark:
     * subjects: 化学
     * subjects: 物理
     * subjects: 历史
     * rank:
     * majorName:
     * schoolName:
     */
    @GetMapping("/volunteer/list")
    public R<List<Volunteer>> getRecommend(Integer mark, Integer rank, String schoolName, String majorName, String[] subjects, int pageNum, int pageSize) {
        Page<Volunteer> volunteerPage = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Volunteer> volunteerLambdaQueryWrapper = new LambdaQueryWrapper<>();
        volunteerLambdaQueryWrapper.like(schoolName != null, Volunteer::getSchoolName, schoolName);
        volunteerLambdaQueryWrapper.like(majorName != null, Volunteer::getMajorName, majorName);
        volunteerLambdaQueryWrapper.orderByDesc(Volunteer::getVolunteerScore);
        volunteerLambdaQueryWrapper.eq(Volunteer::getYear,"2022");
        if(mark != null){
            int score = mark - 437 + 443;
            System.out.println(score);
            volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 20);
            volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 20);

        }

        volunteerService.page(volunteerPage, volunteerLambdaQueryWrapper);
        List<Volunteer> list = new ArrayList<>();
        list = volunteerPage.getRecords();

        return R.success(list, volunteerPage.getTotal());
    }

/*    *//**
     * 位次法
     * @param mark 分数
     * @param rank 排名
     *
     * @return
     *//*                                                        //一段线
    public static int getPosition(Integer mark, Integer rank, Integer borderline){

        return  mark - 437 + borderline;
    }*/
}
