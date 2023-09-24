package com.sdau.gksystem.mapper;

import com.sdau.gksystem.pojo.major;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MajorMapper {


    List<major> list( @Param("majorName")String majorName, @Param("argement")String argement, @Param("category")String category, @Param("typee")String typee, @Param("code")String code);


    //根据学校名找专业
    @Select("select major_name, major_category, major_level, major_number from nemt.major where major_name in (select major_name from nemt.volunteer where school_name like concat('%',#{majorName},'%') and year = 2021)or major_category in (select major_name from nemt.volunteer where school_name like concat('%',#{majorName},'%') and year = 2021)")
    List<major> getMajorBySchoolName(String majorName);
    @Select("select major_name, major_category category, major_level argement, major_number code ,major_introduction from nemt.major where id=#{id}")
    major getDateById(Long id);
}
