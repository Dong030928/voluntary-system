package com.sdau.gksystem.pojo;

import lombok.Data;

@Data
public class school {

    private Integer id;

    private String schoolName;

    private String handleType;

    private String schoolLevel;//实际表中的院校层次

    private String schoolType;//实际表中的办学类型


    private String schoolAddress;

    private String argement;

    private String schoolPhone;

    private String schoolUrl;

    private String schoolIntroduction;


}
