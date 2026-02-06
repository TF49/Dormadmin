package Dorm.entity;
/**
 * 宿舍信息实体类
 */
import lombok.Data;

@Data
public class Dormitory
{
    private Integer id;
    private Integer buildingId;//楼宇号
    private String buildingName;//楼宇名称，来自于building表中的name字段
    private String name;
    private Integer type;//房间类型，4人间，6人间
    private Integer available;//空余床位数，0表示无床位
    private String telephone;
}
