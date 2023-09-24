package com.sdau.demos.controller;

import com.sdau.demos.common.R;
import com.sdau.demos.pojo.PageBean;
import com.sdau.demos.pojo.School;
import com.sdau.demos.service.SchoolService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/school/school")
public class SchoolController {
    @Autowired
    SchoolService schoolService;


@GetMapping("/list")
    public R<List<School>> list(String schoolName, String argement, String handleType, String address, String city, Integer pageNum , Integer pageSize){
    System.out.println("触发！");

    PageBean pageBean = schoolService.list(schoolName,argement,handleType,address,city,pageNum,pageSize);

    return R.success(pageBean.getRecords(),pageBean.getTotal());

    }

    @GetMapping("/index/{id}")
    public R<School> getDateById(@PathVariable Long id){

      return R.success(schoolService.getDateById(id),1);


    }

}

