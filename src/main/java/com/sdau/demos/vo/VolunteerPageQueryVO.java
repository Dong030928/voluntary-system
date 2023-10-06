package com.sdau.demos.vo;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VolunteerPageQueryVO {
    private Integer id;
    private String volunteerScore;
    private String volunteerSubject;
    private String volunteerBatch;
    private String majorName;
    private String schoolName;
    private String year;
    private String admissionRank;
    private Integer MajorId;
    private Integer SchoolId;


    /**
     * 3 冲
     * 2 稳
     * 1 保
     */
    private Integer markLevel;
}

