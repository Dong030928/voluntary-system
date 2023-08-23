package com.sdau.demos.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class School {
    private Integer id;
    private String schoolName;
    private String schoolType;
    private String schoolAddress;
    private String schoolUrl;
    private String schoolPhone;
    private String schoolLevel;
    private String schoolIntroduction;
}
