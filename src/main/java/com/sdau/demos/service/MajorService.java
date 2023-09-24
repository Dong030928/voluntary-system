package com.sdau.demos.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sdau.demos.pojo.PageBean;
import com.sdau.demos.pojo.Major;


public interface MajorService extends IService<Major> {
    PageBean<Major> list(String majorName, String argement, String category, String typee, String code, Integer pageNum, Integer pageSize);

    Major getDateById(Long id);

    // PageBean<major> list(String majorName,String argement,String category,String typee,String code,Integer pageNum,Integer pageSize);

   // major getDateById(Long id);
}
