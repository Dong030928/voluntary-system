package com.sdau.demos.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sdau.demos.pojo.Volunteer;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface VolunteerMapper extends BaseMapper<Volunteer> {
}
