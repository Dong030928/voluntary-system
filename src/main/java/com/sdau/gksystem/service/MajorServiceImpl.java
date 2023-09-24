package com.sdau.gksystem.service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.github.pagehelper.PageHelper;
import com.sdau.gksystem.mapper.MajorMapper;
import com.sdau.gksystem.pojo.PageBean;
import com.sdau.gksystem.pojo.major;
import com.sdau.gksystem.pojo.school;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MajorServiceImpl implements MajorService{
@Autowired
    MajorMapper majorMapper;


    @Override
    public PageBean<major> list(String majorName,String argement,String category,String typee,String code,Integer pageNum,Integer pageSize) {

      //  System.out.println(majorName+' '+argement+' '+"category");

        //majorMapper.list(majorName, argement,"category",typee,code);

        PageHelper.startPage(pageNum,pageSize);
        List<major> majors = majorMapper.list(majorName,argement,category,typee,code);
      //  System.out.println(majors);

        Page<major> myPage= (Page<major>) majors;

        PageBean pageBean=new PageBean(myPage.getTotal(),myPage.getResult());

        // System.out.println(pageBean);
        return pageBean;
    }

    @Override
    public major getDateById(Long id) {

        return majorMapper.getDateById(id);
    }
}
