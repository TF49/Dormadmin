package Dorm.entity;

import lombok.Data;
/**
 * 迁出信息类
 */
@Data
public class Moveout
{
    private Integer id;
    private Integer studentId;
    private String studentName;
    private Integer dormitoryId;
    private String dormitoryName;
    private String reason;
    private String createDate;
}
