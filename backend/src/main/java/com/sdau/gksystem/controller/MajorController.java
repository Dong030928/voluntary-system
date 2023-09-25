package com.sdau.gksystem.controller;

import com.sdau.gksystem.common.R;
import com.sdau.gksystem.pojo.PageBean;
import com.sdau.gksystem.pojo.major;
import com.sdau.gksystem.pojo.school;
import com.sdau.gksystem.service.MajorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("major/major")
public class MajorController {

    @Autowired
    MajorService majorService;
    @GetMapping("/list")
    public R<List<major>> list(String majorName,String argement,String category,String typee,String code,Integer pageNum,Integer pageSize){


        PageBean pageBean = majorService.list(majorName,argement,category,typee,code,pageNum,pageSize);

        return R.success(pageBean.getRecords(),pageBean.getTotal());

    };
    @GetMapping("/{id}")
    public R<major> getDateById(@PathVariable Long id){
        System.out.println(R.success(majorService.getDateById(id),1));
        return R.success(majorService.getDateById(id),1);


    }

}
