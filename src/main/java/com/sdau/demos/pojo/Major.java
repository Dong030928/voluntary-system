package com.sdau.demos.pojo;


import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

@Data
public class Major {

    private Integer id;

    private String majorName;

    @TableField("major_level")
    private String argement;

    @TableField("major_category")
    private String category;

    private String majorIntroduction;

    @TableField("major_number")
    private String code;


}
