package com.sdau.gksystem.controller;

import com.sdau.gksystem.common.R;
import com.sdau.gksystem.pojo.PageBean;
import com.sdau.gksystem.pojo.school;
import com.sdau.gksystem.service.SchoolService;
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
    public R<List<school>> list(String schoolName,String argement,String handleType,String address,String city,Integer pageNum ,Integer pageSize){
    System.out.println("触发！");
  //  System.out.println( R.success(schoolService.list(),schoolService.list().size()).toString());
    PageBean pageBean = schoolService.list(schoolName,argement,handleType,address,city,pageNum,pageSize);

    return R.success(pageBean.getRecords(),pageBean.getTotal());

    }

    @GetMapping("/index/{id}")
    public R<school> getDateById(@PathVariable Long id){

      return R.success(schoolService.getDateById(id),1);


    }

}

