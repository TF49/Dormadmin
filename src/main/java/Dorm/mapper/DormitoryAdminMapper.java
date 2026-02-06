package Dorm.mapper;

/**
 * 宿舍管理员管理Mapper代理类
 */
import Dorm.entity.DormitoryAdmin;
import java.util.List;

public interface DormitoryAdminMapper
{
    /**
     * 获取所有宿舍管理员列表
     * @return 包含所有宿舍管理员信息的列表
     */
    public List<DormitoryAdmin> list();
    
    /**
     * 根据账号搜索宿舍管理员
     * @param value 账号信息
     * @return 匹配账号的宿舍管理员列表
     */
    public List<DormitoryAdmin> searchByUsername(String value);
    
    /**
     * 根据姓名搜索宿舍管理员
     * @param value 姓名信息
     * @return 匹配姓名的宿舍管理员列表
     */
    public List<DormitoryAdmin> searchByName(String value);
    
    /**
     * 根据电话号码搜索宿舍管理员
     * @param value 电话号码信息
     * @return 匹配电话号码的宿舍管理员列表
     */
    public List<DormitoryAdmin> searchByTelephone(String value);
    
    /**
     * 添加新的宿舍管理员
     * @param dormitoryAdmin 要添加的宿舍管理员对象
     */
    public void add(DormitoryAdmin dormitoryAdmin);
    
    /**
     * 根据ID删除宿舍管理员
     * @param id 要删除的宿舍管理员ID
     */
    public void delete(Integer id);
    
    /**
     * 更新宿舍管理员信息
     * @param dormitoryAdmin 包含更新信息的宿舍管理员对象
     */
    public void update(DormitoryAdmin dormitoryAdmin);

    //根据宿管用户名查询（用以登陆检测）
    public DormitoryAdmin findByUserName(String username);
}