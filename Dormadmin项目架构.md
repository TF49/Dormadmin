## 项目整体结构回顾

这个宿舍管理系统采用了典型的Java Web分层架构：

### 1. 分层架构说明

1. **Controller层（控制层）**
   - 负责处理HTTP请求和响应
   - 协调Service层完成业务逻辑
   - 例如：[StudentController](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/controller/StudentController.java#L13-L79)处理学生相关的HTTP请求

2. **Service层（业务逻辑层）**
   - 实现具体的业务逻辑
   - 调用Mapper层访问数据库
   - 包含接口定义和实现类
   - 例如：[StudentService](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/StudentService.java#L8-L42)定义学生管理的业务接口，[StudentServiceImpl](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/impl/StudentServiceImpl.java#L14-L149)实现具体逻辑

3. **Mapper层（数据访问层）**
   - 负责与数据库交互
   - 使用MyBatis框架实现ORM映射
   - 包含接口和对应的XML映射文件
   - 例如：[StudentMapper](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/mapper/StudentMapper.java#L11-L65)定义数据访问接口，[StudentMapper.xml](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/mapper/StudentMapper.xml)实现SQL映射

4. **Entity层（实体层）**
   - 对应数据库中的表结构
   - 用于在各层之间传递数据
   - 例如：[Student](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/entity/Student.java#L8-L23)实体类对应学生表

5. **View层（视图层）**
   - 使用JSP技术实现前端页面
   - 展示数据和接收用户输入
   - 例如：[studentAdmin.jsp](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/webapp/studentAdmin.jsp)展示学生管理界面

## 关键技术点详解

### 1. 接口和实现类（Interface & Implementation）

#### 接口定义 - [StudentService](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/StudentService.java#L8-L42)
```java
public interface StudentService {
    // 定义方法签名，但不提供具体实现
    public List<Student> list();
    public void add(Student student);
    public void update(Student student);
    // ... 其他方法
}
```


接口只是定义了学生管理应该具备的功能，比如：
- [list()](file://D:\Developer%20Tool\IDEA\JAVAEE\Dormadmin\src\main\java\Dorm\mapper\StudentMapper.java#L14-L14) - 列出所有学生
- [add(Student student)](file://D:\Developer%20Tool\IDEA\JAVAEE\Dormadmin\src\main\java\Dorm\mapper\StudentMapper.java#L17-L17) - 添加学生
- [update(Student student)](file://D:\Developer%20Tool\IDEA\JAVAEE\Dormadmin\src\main\java\Dorm\mapper\StudentMapper.java#L20-L20) - 更新学生信息

但它没有说明这些功能具体如何实现。

#### 实现类 - [StudentServiceImpl](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/impl/StudentServiceImpl.java#L14-L149)
```java
@Service
public class StudentServiceImpl implements StudentService {
    @Override
    public List<Student> list() {
        // 这里提供了具体实现
        return studentMapper.list();
    }
    
    @Override
    public void add(Student student) {
        // 这里提供了具体实现
        // 获取系统时间
        Date date = new Date();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        student.setCreateDate(format.format(date));
        studentMapper.add(student);
        // 添加一个学生，减少一个床位
        dormitoryMapper.subAvailable(student.getDormitoryId());
    }
    
    // ... 其他方法的具体实现
}
```


实现类 [StudentServiceImpl](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/impl/StudentServiceImpl.java#L14-L149) 必须实现接口中定义的所有方法，并提供具体业务逻辑。

#### 在Controller中的使用
```java
@Controller
public class StudentController {
    @Autowired
    private StudentService studentService; // 注意：这里使用的是接口类型
    
    @GetMapping("/list")
    public ModelAndView list() {
        // 调用接口方法，实际执行的是实现类中的具体逻辑
        modelAndView.addObject("list", studentService.list());
        return modelAndView;
    }
}
```


在 [StudentController](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/controller/StudentController.java#L13-L79) 中，我们声明的是接口类型 [StudentService](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/StudentService.java#L8-L42)，但Spring框架会自动注入其具体实现类 [StudentServiceImpl](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/impl/StudentServiceImpl.java#L14-L149) 的实例。

### 2. Mapper接口和XML映射

#### Mapper接口定义 - [StudentMapper](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/mapper/StudentMapper.java#L11-L65)
```java
public interface StudentMapper {
    public List<Student> list();
    public void add(Student student);
    public void update(Student student);
    public void delete(Integer id);
    // ... 其他方法
}
```


[StudentMapper](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/mapper/StudentMapper.java#L11-L65) 接口定义了对学生表进行操作的方法，但只声明方法签名，不提供具体实现。

#### SQL映射文件 - [StudentMapper.xml](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/mapper/StudentMapper.xml)
```xml
<mapper namespace="Dorm.mapper.StudentMapper">
    <!--查询所有学生-->
    <select id="list" resultType="Student">
        select s.id,s.number,s.name name,s.gender,
               s.dormitory_id dormitoryId,d.name dormitoryName,
               s.state,s.create_date createDate
        from student s,dormitory d where s.dormitory_id = d.id
    </select>

    <insert id="add">
        insert into student(number,name,gender,dormitory_id,state,create_date)
        values(#{number},#{name},#{gender},#{dormitoryId},'入住',#{createDate})
    </insert>
    
    <!-- 其他SQL映射 -->
</mapper>
```


#### 工作原理
1. **方法与SQL映射**：XML文件中的每个SQL语句通过[id](file://D:\Developer%20Tool\IDEA\JAVAEE\Dormadmin\src\main\java\Dorm\entity\Student.java#L13-L13)属性与Mapper接口中的方法名对应
2. **参数传递**：方法参数通过`#{}`表达式传递给SQL语句
3. **结果映射**：查询结果通过`resultType`属性映射为Java对象

#### 在Service中的使用
```java
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper; // 注入Mapper接口
    
    @Override
    public List<Student> list() {
        // 调用Mapper接口方法，实际执行的是XML中定义的SQL
        return studentMapper.list();
    }
    
    @Override
    public void add(Student student) {
        // 执行插入操作
        studentMapper.add(student);
        // 其他业务逻辑...
        dormitoryMapper.subAvailable(student.getDormitoryId());
    }
}
```


### 3. 项目整体流程

#### 请求处理流程
1. 用户在浏览器中发起请求（如访问学生管理页面）
2. 请求被Spring MVC的DispatcherServlet接收
3. 根据URL映射找到对应的Controller方法
4. Controller调用相应的Service处理业务逻辑
5. Service调用Mapper访问数据库
6. Mapper通过MyBatis执行SQL操作数据库
7. 数据返回给Service进行处理
8. Service将结果返回给Controller
9. Controller将数据封装到ModelAndView中
10. 视图解析器将ModelAndView渲染成JSP页面
11. 页面返回给浏览器展示给用户

#### 具体示例：学生迁出流程
1. 用户访问`/moveout/list`查看可迁出学生列表
2. [MoveoutController](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/controller/MoveoutController.java#L14-L71)的list()方法被调用
3. 调用[StudentService](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/StudentService.java#L8-L42)的moveoutList()方法获取状态为"入住"的学生
4. [StudentServiceImpl](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/impl/StudentServiceImpl.java#L14-L149)调用[StudentMapper](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/mapper/StudentMapper.java#L11-L65)查询数据库
5. 结果返回到Controller，封装到ModelAndView
6. 渲染[moveoutAdmin.jsp](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/webapp/moveoutAdmin.jsp)页面展示学生列表

当用户执行迁出操作时：
1. 用户填写迁出原因并提交表单到`/moveout/register`
2. [MoveoutController](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/controller/MoveoutController.java#L14-L71)的register()方法被调用
3. 调用[StudentService](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/StudentService.java#L8-L42)的moveout()方法处理迁出逻辑
4. [StudentServiceImpl](file:///D:/Developer%20Tool/IDEA/JAVAEE/Dormadmin/src/main/java/Dorm/service/impl/StudentServiceImpl.java#L14-L149)中执行：
   - 更新学生状态为"迁出"
   - 增加宿舍的空余床位数
   - 将迁出记录插入moveout表
5. 重定向到迁出列表页面

## 总结

通过完成这个宿舍管理系统项目，您应该掌握了以下关键技能：

1. **Java Web开发基础**：理解了MVC架构模式和分层设计理念
2. **Spring框架**：学会了依赖注入、面向接口编程等核心概念
3. **MyBatis框架**：掌握了ORM映射、Mapper接口和XML配置的使用
4. **前端技术**：熟悉了JSP、HTML、CSS、JavaScript和Bootstrap的使用
5. **数据库操作**：理解了如何通过MyBatis进行数据库的增删改查操作
6. **项目开发流程**：体验了从需求分析到系统设计再到编码实现的完整过程