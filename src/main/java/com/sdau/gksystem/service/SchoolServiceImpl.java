package com.sdau.gksystem.service;
//import com.github.pagehelper.Page;
//import com.github.pagehelper.PageHelper;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sdau.gksystem.mapper.SchoolMapper;
import com.sdau.gksystem.pojo.PageBean;
import com.sdau.gksystem.pojo.school;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class SchoolServiceImpl implements SchoolService{

     @Autowired
     SchoolMapper schoolMapper;


     @Override
     public PageBean list(String schoolName,String argement,String handleType,String address,String city,Integer page,Integer pageSize) {
//         System.out.println(page);
//         System.out.println(schoolName);
         PageHelper.startPage(page, pageSize);

         List<school> schools= schoolMapper.list(schoolName,argement,handleType,address,city);
        //增加学校图片url
         for(school s : schools) {
             s.setSchoolImgURL("http://106.54.234.147/icon/image/" + s.getSchoolName() + ".jpg");
         }
         Page<school> myPage= (Page<school>) schools;
         PageBean pageBean=new PageBean(myPage.getTotal(),myPage.getResult());

          return pageBean;
     }

    @Override
    public school getDateById(Long id) {
      school s=  schoolMapper.getDateById(id);
        //增加学校图片url
        s.setSchoolImgURL("http://106.54.234.147/icon/image/" + s.getSchoolName() + ".jpg");

         return s;
    }
}
