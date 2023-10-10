package com.sdau.demos.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sdau.demos.mapper.UserVolunteerMapper;
import com.sdau.demos.mapper.MajorMapper;
import com.sdau.demos.mapper.SchoolMapper;
import com.sdau.demos.mapper.VolunteerMapper;
import com.sdau.demos.pojo.Major;
import com.sdau.demos.pojo.PageBean;
import com.sdau.demos.pojo.User;
import com.sdau.demos.pojo.UserVolunteer;
import com.sdau.demos.pojo.School;
import com.sdau.demos.pojo.Volunteer;
import com.sdau.demos.service.VolunteerService;
import com.sdau.demos.service.impl.utils.UserDetailsImpl;
import com.sdau.demos.vo.VolunteerPageQueryVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class VolunteerServiceImpl extends ServiceImpl<VolunteerMapper, Volunteer> implements VolunteerService {

    @Autowired
    VolunteerMapper volunteerMapper;

    @Autowired
    private UserVolunteerMapper userVolunteerMapper;

    @Autowired
    MajorMapper majorMapper;

    @Autowired
    SchoolMapper schoolMapper;



    public Integer getAvgRank(Integer mark) {

        if (mark==null)return null;

        Integer rank = 0;
        int score = 0;     // 线差法算出今年分数对应 22年 的分数（中低分段用）


            score = mark - 437 + 443;

            LambdaQueryWrapper<Volunteer> lqw = new LambdaQueryWrapper<>();
            lqw.eq(Volunteer::getYear, "2022")
                    .eq(Volunteer::getVolunteerScore, score)
                    .select(Volunteer::getAdmissionRank);

            List<Volunteer> lists = volunteerMapper.selectList(lqw);


            rank = 0;
            for (Volunteer volunteer : lists) {     // 求平均排名
                rank += Integer.parseInt(volunteer.getAdmissionRank());
            }

            if(lists.size() != 0) {
                rank /= lists.size();
            }
            System.out.println("平均排名是:"+rank);

        return rank;
    }






    @Override
    public PageBean listByRank(Integer mark, String schoolName, String majorName, List<String> subjects, Integer pageNum, Integer pageSize) {

        Integer rank =null;
        if (mark!=null)
            rank = getAvgRank(mark);
        else rank=-1;

        LambdaQueryWrapper<Volunteer> wrapper = new LambdaQueryWrapper<>();



    //筛选选课
        if (subjects != null) {
            while(subjects.size()<3)
                subjects.add(null);

            wrapper.and(
                    (qr -> qr.like(subjects.get(0) != null && !subjects.get(0).equals(""), Volunteer::getVolunteerSubject, subjects.get(0))
                            .or().like(subjects.size()>=2 &&subjects.get(1) != null && !subjects.get(1).equals(""), Volunteer::getVolunteerSubject, subjects.get(1))
                            .or().like(subjects.size()>=3 &&subjects.get(2) != null && !subjects.get(2).equals(""), Volunteer::getVolunteerSubject, subjects.get(2))
                            .or().like(Volunteer::getVolunteerSubject, "不限")
                    )
            );
        }

        //筛选其他条件
        wrapper.like(schoolName != null,
                        Volunteer::getSchoolName,
                        schoolName)
                .like(majorName != null, Volunteer::getMajorName, majorName)
                .orderByDesc(Volunteer::getVolunteerScore)
                .eq(Volunteer::getYear, "2022")
                .between(rank != -1,
                        Volunteer::getAdmissionRank,
                        rank-2000,rank+2000);//位次相差+-2000




        return pageList(pageNum, pageSize, wrapper);


    }



    PageBean pageList(Integer pageNum, Integer pageSize,LambdaQueryWrapper<Volunteer> wrapper) {
        //需要提交的VolunteerPageQueryVO数组
        List<VolunteerPageQueryVO> voList= new ArrayList<>();
        //查询到的Volunteer数组
        List<Volunteer> oldList;
        //每页的新大小，防止最后一页大小改变
        int newSize;long total;
        //是否分页
        if (pageNum == null || pageSize == null||pageNum==0||pageSize==0)
        {
            oldList = volunteerMapper.selectList(wrapper);
            newSize = oldList.size();
            total = (long) oldList.size();
        }
else {




        PageHelper.startPage(pageNum, pageSize);
        List<Volunteer> list = volunteerMapper.selectList(wrapper);
        Page<Volunteer> myPage = (Page<Volunteer>) list;


        //查询到的Volunteer数组
        oldList = myPage.getResult();
        //每页的新大小，防止最后一页大小改变
         newSize = myPage.getResult().size();
         total = myPage.getTotal();
    }
        //根据Volunteer数组生成VolunteerPageQueryVO数组
        for (int i = 0; i < newSize; i++ ) {
            VolunteerPageQueryVO vo = new VolunteerPageQueryVO();
            BeanUtils.copyProperties(oldList.get(i),vo);

            //增加schoolId
            LambdaQueryWrapper<School> schoolQueryWrapper = new LambdaQueryWrapper<>();
            schoolQueryWrapper.eq(School::getSchoolName,vo.getSchoolName()).eq(School::getArgement,"普通本科");
            School school = schoolMapper.selectOne(schoolQueryWrapper);
            if (school!=null)
                vo.setSchoolId(school.getId());

            //增加MajorId
            LambdaQueryWrapper<Major> majorQueryWrapper = new LambdaQueryWrapper<>();
            majorQueryWrapper.eq(Major::getMajorName,vo.getMajorName()).eq(Major::getArgement,"普通本科");
            Major major = majorMapper.selectOne(majorQueryWrapper);
            if (major!=null)
                vo.setMajorId(major.getId());

            voList.add(vo);
        }

    return  new PageBean(total, voList);


    };


    @Override
    public JSONObject getUserVolunteerList(Integer page) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();
        Integer userId = user.getId();

        PageHelper.startPage(page, 10);

        QueryWrapper<UserVolunteer> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId).orderByAsc("admission_rank");
        List<UserVolunteer> userVolunteerList = userVolunteerMapper.selectList(queryWrapper);
        Page<UserVolunteer> myPage = (Page<UserVolunteer>) userVolunteerList;

        JSONObject resp = new JSONObject();
        List<JSONObject> lists = new LinkedList<>();

        for (UserVolunteer userVolunteer: userVolunteerList) {
            JSONObject item = new JSONObject();

            item.put("id", userVolunteer.getId());
            item.put("markLevel", userVolunteer.getMarkLevel());
            item.put("schoolName", userVolunteer.getSchoolName());
            item.put("majorName", userVolunteer.getMajorName());
            item.put("volunteerBatch", userVolunteer.getVolunteerBatch());
            item.put("admissionRank", userVolunteer.getAdmissionRank());
            item.put("volunteerSubject", userVolunteer.getVolunteerSubject());

            lists.add(item);
        }

        resp.put("result", "获取列表成功！");
        resp.put("list", lists);
        resp.put("total_records", myPage.getTotal());

        return resp;
    }

    @Override
    public Map<String, String> storeVolunteerTable(List<UserVolunteer> volunteerList) {
        UsernamePasswordAuthenticationToken authenticationToken =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserDetailsImpl loginUser = (UserDetailsImpl) authenticationToken.getPrincipal();
        User user = loginUser.getUser();

        Integer userId = user.getId();

        QueryWrapper<UserVolunteer> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        userVolunteerMapper.delete(queryWrapper);

        for (UserVolunteer dto: volunteerList) {
            UserVolunteer userVolunteer = new UserVolunteer();
            BeanUtils.copyProperties(dto, userVolunteer);
            userVolunteer.setUserId(userId);

            userVolunteerMapper.insert(userVolunteer);
        }

        Map<String, String> resp = new HashMap<>();
        resp.put("result", "导入我的志愿表成功！");

        return resp;
    }

    @Override
    public Map<String, String> deleteUserVolunteerById(Integer id) {
        Map<String, String> map = new HashMap<>();

        userVolunteerMapper.deleteById(id);
        map.put("result", "删除成功！");

        return map;
    }


}
