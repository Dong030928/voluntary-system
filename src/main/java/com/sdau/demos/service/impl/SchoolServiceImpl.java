package com.sdau.demos.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;

import com.sdau.demos.mapper.SchoolMapper;
import com.sdau.demos.pojo.School;
import com.sdau.demos.service.SchoolService;
import com.sdau.demos.pojo.PageBean;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class SchoolServiceImpl extends ServiceImpl<SchoolMapper, School> implements SchoolService {

     @Autowired
     SchoolMapper schoolMapper;


     @Override
     public PageBean list(String schoolName,String argement,String handleType,String address,String city,Integer page,Integer pageSize) {

         PageHelper.startPage(page, pageSize);

         List<School> schools=  lambdaQuery()
                 .like(schoolName!=null && !schoolName.equals(""), School::getSchoolName,schoolName)
                 .like(handleType!=null && !handleType.equals(""), School::getHandleType,handleType)
                 .eq(argement!=null && !argement.equals(""), School::getArgement,argement)
                 .like(city!=null && !city.equals(""), School::getSchoolAddress,city)
                 .list();


        //增加学校图片url
         for(School s : schools) {
             s.setSchoolImgURL("http://106.54.234.147/icon/image/" + s.getSchoolName() + ".jpg");
         }
         Page<School> myPage= (Page<School>) schools;
         PageBean pageBean=new PageBean(myPage.getTotal(),myPage.getResult());

          return pageBean;
     }

    @Override
    public School getDateById(Long id) {
      School s=  getById(id);
        //增加学校图片url
        s.setSchoolImgURL("http://106.54.234.147/icon/image/" + s.getSchoolName() + ".jpg");

         return s;
    }
}
