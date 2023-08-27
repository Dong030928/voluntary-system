package com.sdau.gksystem.service;

import com.sdau.gksystem.pojo.PageBean;
import com.sdau.gksystem.pojo.major;
import org.springframework.stereotype.Service;


public interface MajorService {

    PageBean<major> list(String majorName,String argement,String category,String typee,String code,Integer pageNum,Integer pageSize);

    major getDateById(Long id);
}
