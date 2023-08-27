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

         PageHelper.startPage(page,pageSize);
         List<school> schools= schoolMapper.list(schoolName,argement,handleType,address,city);
//

         Page<school> myPage= (Page<school>) schools;
         PageBean pageBean=new PageBean(myPage.getTotal(),myPage.getResult());

          return pageBean;

     }

    @Override
    public school getDateById(Long id) {

         return schoolMapper.getDateById(id);

    }
}
