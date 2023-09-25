//package com.sdau.demos.utils;
//
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
//import com.sdau.demos.pojo.Volunteer;
//
//import java.util.List;
//
//public class CheckUtils {
//
//    public static getAvgRank(Integer mark){
//        int score = 0;
//        if (mark != null ) {
//            score = mark - 437 + 443;
//
//            LambdaQueryWrapper<Volunteer> lqw = new LambdaQueryWrapper<>();
//            lqw.eq(Volunteer::getYear, "2022")
//                    .eq(Volunteer::getVolunteerScore, score)
//                    .select(Volunteer::getAdmissionRank);
//
//            List<Volunteer> lists = volunteerMapper.selectList(lqw);
//
//
//            rank = 0;
//            for (Volunteer volunteer : lists) {     // 求平均排名
//                rank += Integer.parseInt(volunteer.getAdmissionRank());
//            }
//
//            if(lists.size() != 0) {
//                rank /= lists.size();
//            }
//            System.out.println("平均排名是:"+rank);
//        }
//
//    }
//
//}
