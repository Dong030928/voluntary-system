package com.sdau.demos.service;

import com.sdau.demos.pojo.PageBean;
import com.sdau.demos.pojo.School;


public interface SchoolService {
    PageBean list(String schoolName, String argement, String handleType, String address, String city, Integer page, Integer pagesize);

    School getDateById(Long id);
    // @Autowired
   // SchoolMapper schoolMapper;

}
