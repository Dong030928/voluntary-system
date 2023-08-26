package com.sdau.gksystem.mapper;

import com.sdau.gksystem.pojo.major;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MajorMapper {


    List<major> list(String majorName, String argement, String category, String typee, String code);
}
