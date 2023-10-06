package com.sdau.demos.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserVolunteer {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer userId;
    private Integer markLevel;
    private String schoolName;
    private String majorName;
    private String volunteerBatch;
    private Integer admissionRank;
    private String volunteerSubject;
}
