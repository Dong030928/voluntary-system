package com.sdau.demos.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class School {

    private Integer id;

    private String schoolName;
    @TableField("school_type")
    private String handleType;

    private String schoolAddress;
    @TableField("school_level")
    private String argement;

    private String schoolPhone;

    private String schoolUrl;

    private String schoolIntroduction;
    @TableField(exist = false)
    private String schoolImgURL;

}
