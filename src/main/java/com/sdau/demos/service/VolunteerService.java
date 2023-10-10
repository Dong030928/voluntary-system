package com.sdau.demos.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sdau.demos.common.R;
import com.sdau.demos.pojo.PageBean;
import com.sdau.demos.pojo.UserVolunteer;
import com.sdau.demos.pojo.Volunteer;
import com.sdau.demos.vo.VolunteerPageQueryVO;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

public interface VolunteerService extends IService<Volunteer>{
   public Integer getAvgRank(Integer mark);
   public PageBean listByRank(Integer mark, String schoolName, String majorName, List<String> subjects, Integer pageNum, Integer pageSize);
   JSONObject getUserVolunteerList(Integer page);
   Map<String, String> storeVolunteerTable(List<UserVolunteer> volunteerList);
   Map<String, String> deleteUserVolunteerById(Integer id);


//    List<VolunteerPageQueryVO> noPageList(Integer mark,
//                                          String schoolName,
//                                          String majorName,
//                                          List<String> subjects
//    ) ;
}
