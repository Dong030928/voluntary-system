package com.sdau.demos.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sdau.demos.pojo.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
