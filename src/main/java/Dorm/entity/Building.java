package Dorm.entity;

import lombok.Data;

@Data
public class Building
{
   private Integer id;
   private String name;
   private String introduction;//介绍
   private Integer adminId;//宿管id
   private String adminName;//宿管姓名
}
