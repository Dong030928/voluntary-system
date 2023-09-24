package com.sdau.gksystem.mapper;

import com.sdau.gksystem.pojo.school;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SchoolMapper {

//@Select("select * from nemt.school")
//List<school> list();
List<school> list(@Param("schoolName")String schoolName, @Param("argement")String argement, @Param("handleType")String handleType, @Param("address")String address, @Param("city")String city);

@Select("select * from nemt.school where id = #{id}")
    school getDateById(Long id);
}
