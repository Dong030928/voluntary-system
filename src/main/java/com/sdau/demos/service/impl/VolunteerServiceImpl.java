package com.sdau.demos.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sdau.demos.mapper.VolunteerMapper;
import com.sdau.demos.pojo.Volunteer;
import com.sdau.demos.service.VolunteerService;
import org.springframework.stereotype.Service;

@Service
public class VolunteerServiceImpl extends ServiceImpl<VolunteerMapper, Volunteer> implements VolunteerService {

}
