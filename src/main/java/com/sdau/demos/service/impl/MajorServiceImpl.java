package com.sdau.demos.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;

import com.sdau.demos.mapper.MajorMapper;
import com.sdau.demos.pojo.Major;
import com.sdau.demos.service.MajorService;
import com.sdau.demos.pojo.PageBean;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class MajorServiceImpl extends ServiceImpl<MajorMapper, Major> implements MajorService {
    @Autowired
    MajorMapper majorMapper;


    @Override
    public PageBean<Major> list(String majorName, String argement, String category, String typee, String code, Integer pageNum, Integer pageSize) {





        PageHelper.startPage(pageNum,pageSize);

        List<Major> majors = lambdaQuery()
                .like(majorName!=null && !majorName.equals(""), Major::getMajorName,majorName)
                .like(category!=null && !category.equals(""), Major::getCategory,category)
                .eq(code!=null && !code.equals(""), Major::getCode,code)
                .eq(argement!=null && !argement.equals(""), Major::getArgement,argement)
                .list();


        Page<Major> myPage= (Page<Major>) majors;

        PageBean pageBean=new PageBean(myPage.getTotal(),myPage.getResult());


        return pageBean;
    }

    @Override
    public Major getDateById(Long id) {

        return getById(id);
    }
}
