package Dorm.entity;

import lombok.Data;


/**
 * 学生实体类
 */
@Data
public class Student
{
    private Integer id;
    private String number;
    private String name;
    private String gender;
    private Integer dormitoryId;//宿舍号
    private Integer oldDormitoryId;//旧宿舍号
    private String dormitoryName;//宿舍名称，为dormitory中name字段的别名
    private String state;//状态
    private String createDate;
}
