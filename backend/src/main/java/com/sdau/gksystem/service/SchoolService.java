package com.sdau.gksystem.service;

import com.sdau.gksystem.pojo.PageBean;
import com.sdau.gksystem.pojo.school;

import java.util.List;


public interface SchoolService {
    PageBean list(String schoolName,String argement,String handleType,String address,String city,Integer page,Integer pagesize);

    school getDateById(Long id);
    // @Autowired
   // SchoolMapper schoolMapper;

}
