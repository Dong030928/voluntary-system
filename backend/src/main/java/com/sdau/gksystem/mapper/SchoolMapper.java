package com.sdau.gksystem.mapper;

import com.sdau.gksystem.pojo.school;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SchoolMapper {

//@Select("select * from nemt.school")
//List<school> list();
List<school> list(String schoolName,String argement,String handleType,String address,String city);

@Select("select * from nemt.school where id = #{id}")
    school getDateById(Long id);
}
