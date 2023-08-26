package com.sdau.gksystem.service;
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
         // System.out.println(schoolMapper.list().toString());// schoolMapper.list().toString();
//         log.info("到达service层！");
//         schoolMapper.list(schoolName,argement,handleType,address,city);
//         log.info("第一次查询！");
        //if(1==1)return null;
         PageHelper.startPage(page,pageSize);
         List<school> schools= schoolMapper.list(schoolName,argement,handleType,address,city);
schools.forEach((item)->{
item.setArgement(item.getSchoolLevel());
   // item.setArgement("asd");
//    System.out.println(item.getSchoolLevel());
//    System.out.println(item.getArgement());
item.setHandleType(item.getSchoolType());

});
//
//         schools.forEach((item)->{
//             System.out.println(item.getArgement());
//
//         });



         Page<school> myPage= (Page<school>) schools;
         PageBean pageBean=new PageBean(myPage.getTotal(),myPage.getResult());

        // System.out.println(pageBean.toString());
          return pageBean;

     }
}
