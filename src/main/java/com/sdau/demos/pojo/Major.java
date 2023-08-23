package com.sdau.demos.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Major {
    private Integer id;
    private String majorName;
    private String majorLevel;
    private String majorCategory;
    private String majorNumber;
    private String majorIntroduction;
}
