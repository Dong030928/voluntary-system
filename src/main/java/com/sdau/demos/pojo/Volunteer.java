package com.sdau.demos.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Volunteer {
    private Integer id;
    private String volunteerScore;
    private String volunteerSubject;
    private String volunteerBatch;
    private String majorName;
    private String schoolName;
    private String year;
    private String admissionRank;
}
