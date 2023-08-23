package com.sdau.demos.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 本科学校
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Benke {
    private Integer id;
    private String majorName;
    private String collegeCodeName;
    private Integer enrollment;
    private Integer lowest_position;
}
