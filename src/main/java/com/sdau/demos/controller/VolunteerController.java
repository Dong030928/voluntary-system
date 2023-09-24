package com.sdau.demos.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sdau.demos.commmon.R;
import com.sdau.demos.dto.VolunteerDto;
import com.sdau.demos.mapper.VolunteerMapper;
import com.sdau.demos.pojo.Volunteer;
import com.sdau.demos.service.VolunteerService;
import com.sdau.gksystem.pojo.PageBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

@RestController
@Slf4j
@RequestMapping("/volunteer")
public class VolunteerController {

    @Autowired
    private VolunteerService volunteerService;
    @Autowired
    private VolunteerMapper volunteerMapper;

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
    public R<List<Volunteer>> getRecommend(Integer mark, Integer rank,
                                           String schoolName, String majorName, String[] subjects,
                                           int pageNum,
                                           int pageSize) {
        int score = 0;     // 线差法算出今年分数对应 22年 的分数（中低分段用）

        // 传分没传位次，推断预估位次
        if (mark != null && rank == null) {
            score = mark - 437 + 443;

            LambdaQueryWrapper<Volunteer> lqw = new LambdaQueryWrapper<>();
            lqw.eq(Volunteer::getYear, "2022")
                    .eq(Volunteer::getVolunteerScore, score)
                    .select(Volunteer::getAdmissionRank);

            List<Volunteer> lists = volunteerMapper.selectList(lqw);
            System.out.println("List<Volunteer> lists = volunteerMapper.selectList(lqw);开始");
            System.out.println(lists);
            System.out.println("List<Volunteer> lists = volunteerMapper.selectList(lqw);完毕");

            rank = 0;
            for (Volunteer volunteer : lists) {     // 求平均排名
                rank += Integer.parseInt(volunteer.getAdmissionRank());
            }

            if(lists.size() != 0) {
                rank /= lists.size();
            }
            System.out.println("平均排名是:"+rank);
        }

        LambdaQueryWrapper<Volunteer> volunteerLambdaQueryWrapper = new LambdaQueryWrapper<>();
        if (subjects != null) {
            volunteerLambdaQueryWrapper.and(
                    (qr -> qr.like(subjects[0] != null, Volunteer::getVolunteerSubject, subjects[0])
                            .or().like(subjects[1] != null, Volunteer::getVolunteerSubject, subjects[1])
                            .or().like(subjects[2] != null, Volunteer::getVolunteerSubject, subjects[2])
                            .or().like(Volunteer::getVolunteerSubject, "不限")
                    )
            );
        }

        volunteerLambdaQueryWrapper.like(schoolName != null, Volunteer::getSchoolName, schoolName)
                .like(majorName != null, Volunteer::getMajorName, majorName)
                .orderByDesc(Volunteer::getVolunteerScore)
                .eq(Volunteer::getYear, "2022");

        double multi = Math.random() * 0.02 + 0.02;
       //  multi = 1;
        if (mark != null) {
            if (score >= 630) {
                volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 100* multi);
                volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 100* multi);
            } else if (score > 600) {
                volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 20 * multi);
                volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 10 * multi);
            } else if (score > 580) {
                volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 20*multi);
                volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 10*multi);
            } else if (score > 550) {
                volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 10*multi);
                volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 10*multi);
            } else if (score > 530) {
                volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 8*multi);
                volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 10*multi);
            } else if (score > 500) {
                volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 6*multi);
                volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 8*multi);
            } else if (score > 480) {
                volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 8*multi);
                volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 8*multi);
            } else if (score > 460) {
                volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 10*multi);
                volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 10*multi);
            } else {
                volunteerLambdaQueryWrapper.le(Volunteer::getVolunteerScore, score + 10*multi);
                volunteerLambdaQueryWrapper.ge(Volunteer::getVolunteerScore, score - 10*multi);
            }
        }

        PageHelper.startPage(pageNum, pageSize);

        List<Volunteer> list = volunteerMapper.selectList(volunteerLambdaQueryWrapper);
        //volunteerService.page(volunteerPage, volunteerLambdaQueryWrapper);
        System.out.println(list);
        Page<Volunteer> myPage = (Page<Volunteer>) list;

        PageBean pageBean = new PageBean(myPage.getTotal(), myPage.getResult());

//        list = list.subList(0, 10);
        //list = volunteerPage.getRecords();

        return R.success(pageBean.getRecords(), pageBean.getTotal(), rank);
        //return R.error("错误");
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
