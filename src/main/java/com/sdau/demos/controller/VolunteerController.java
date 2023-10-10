package com.sdau.demos.controller;

import com.sdau.demos.common.R;
import com.sdau.demos.common.Result;

import com.sdau.demos.pojo.UserVolunteer;
import com.sdau.demos.service.VolunteerService;
import com.sdau.demos.pojo.PageBean;
import com.sdau.demos.vo.VolunteerPageQueryVO;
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
    public  R<List<VolunteerPageQueryVO>> listByRank(Integer mark,
                                                     String schoolName,
                                                     String majorName,
                                                     @RequestParam(required = false) List<String> subjects,
                                                     Integer pageNum, Integer pageSize) {
if (pageNum == null || pageSize == null){
    pageNum = 0;
    pageSize = 0;
}
        PageBean<VolunteerPageQueryVO> pageBean =   volunteerService.listByRank(mark,schoolName,majorName,subjects,pageNum,pageSize);

        List<VolunteerPageQueryVO> records = pageBean.getRecords();
        Long total= pageBean.getTotal();

        //不同的前百分比
        final Double VOLUNTEER_UP = 0.2;//冲 0.2
        final Double VOLUNTEER_MIDDLE = 0.7;//稳 0.5+0.2
        final Double VOLUNTEER_DOWN = 1.0;//保 0.5+0.2+0.3

        //计算冲稳保
        for(int i = 0 ; i< pageBean.getRecords().size();++i) {
            int index;
            if(pageNum==null||pageNum==0||pageSize==null||pageSize==0)
            {
                index = i;
            }
                else
            index = (pageNum-1 )* pageSize+i;

            Double level = index*1.0 / total;

            /**
             * 1 冲
             * 2 稳
             * 3 保
             */
            if (level  <= VOLUNTEER_UP)
                records.get(i).setMarkLevel(3);
           else if (level  <= VOLUNTEER_MIDDLE)
                records.get(i).setMarkLevel(2);
           else if (level  <= VOLUNTEER_DOWN)
                records.get(i).setMarkLevel(1);


        }
        return R.success(records, total,volunteerService.getAvgRank(mark));
    }

    /**
     * 获取我的志愿表
     * @return
     */
    @GetMapping("/volunteer/get/list")
    public Result getUserVolunteerList(@RequestParam Integer page) {
        return Result.success(volunteerService.getUserVolunteerList(page));
    }

    /**
     * 将我的志愿表存储到数据库
     * @param userVolunteerList
     * @return
     */
    @PostMapping("/volunteer/store")
    public Result storeVolunteerTable(@RequestBody List<UserVolunteer> userVolunteerList) {
        return Result.success(volunteerService.storeVolunteerTable(userVolunteerList));
    }

    @PostMapping("/volunteer/delete")
    public Result deleteUserVolunteerById(@RequestParam Integer id) {
        return Result.success(volunteerService.deleteUserVolunteerById(id));
    }
}
