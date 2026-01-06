# 垃圾管理系统 (Garbage Management System)

一个基于Spring MVC + MyBatis的垃圾分类管理Web应用系统，支持普通用户进行垃圾分类查询、垃圾投放记录管理，以及管理员进行系统管理和数据统计。

## 📋 项目简介

垃圾管理系统是一个帮助用户正确进行垃圾分类的Web应用平台。系统提供垃圾分类信息查询、投放记录管理、反馈建议等功能，同时为管理员提供完善的后台管理功能，包括用户管理、垃圾信息管理、投放记录管理、反馈管理和数据统计等。

## ✨ 主要功能

### 普通用户功能
- **用户注册与登录**：支持用户注册和登录，使用验证码防止恶意注册
- **垃圾分类查询**：查看所有垃圾分类信息和详细指导
- **垃圾搜索**：通过关键词搜索特定垃圾的分类信息
- **垃圾投放记录**：记录用户投放的垃圾信息，系统自动判断分类是否正确
- **反馈建议**：向管理员提交反馈和建议
- **个人中心**：查看和修改个人信息，修改登录密码

### 管理员功能
- **用户管理**：查看所有用户列表，启用/禁用用户，重置用户密码（默认重置为123456）
- **垃圾分类管理**：添加、编辑、删除垃圾分类信息
- **垃圾信息管理**：添加、编辑、删除垃圾详细信息，系统根据分类自动匹配默认图片
- **投放记录管理**：查看所有用户的投放记录，更新处理状态
- **反馈管理**：查看用户反馈，回复反馈，更新反馈处理状态
- **数据统计**：查看投放数量统计、分类统计、准确率统计等

## 🛠️ 技术栈

### 后端技术
- **Spring Framework 6.0.11**
  - Spring MVC：Web层框架
  - Spring JDBC：数据库访问支持
  - Spring TX：事务管理
- **MyBatis 3.5.15**：持久层框架
- **MySQL 5.1.47**：关系型数据库
- **Druid 1.2.15**：数据库连接池
- **BCrypt**：密码加密工具
- **Apache POI 5.2.2**：Office文档处理
- **Jackson 2.15.2**：JSON处理

### 前端技术
- **HTML5 + CSS3**：页面结构和样式
- **JavaScript (ES6+)**：前端交互逻辑
- **AJAX**：异步数据交互

### 开发工具
- **Maven**：项目构建和依赖管理
- **JDK**：Java开发环境（建议使用JDK 17+）
- **Tomcat**：Web应用服务器
- **MySQL**：数据库服务器

## 📁 项目结构

```
Garbage_Management_System/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── hkd/
│   │   │           ├── config/              # 配置类
│   │   │           │   ├── InitConfig.java              # Spring MVC初始化配置
│   │   │           │   ├── SpringConfig.java            # Spring核心配置
│   │   │           │   ├── SpringMvcConfig.java         # Spring MVC配置
│   │   │           │   ├── MybatisConfig.java           # MyBatis配置
│   │   │           │   └── WasteCategoryInitializer.java # 垃圾分类数据初始化
│   │   │           ├── controller/          # 控制器层
│   │   │           │   ├── LoginController.java         # 登录控制器
│   │   │           │   ├── RegisterController.java      # 注册控制器
│   │   │           │   ├── UserController.java          # 用户控制器
│   │   │           │   ├── AdminUserController.java     # 管理员用户管理控制器
│   │   │           │   ├── WasteController.java         # 垃圾信息控制器
│   │   │           │   ├── DisposalRecordController.java # 投放记录控制器
│   │   │           │   ├── FeedBackController.java      # 反馈控制器
│   │   │           │   ├── StatisticsController.java    # 统计控制器
│   │   │           │   └── CaptchaController.java       # 验证码控制器
│   │   │           ├── service/             # 服务层接口
│   │   │           │   └── impl/            # 服务层实现
│   │   │           ├── dao/                 # 数据访问层
│   │   │           ├── domain/              # 实体类
│   │   │           │   ├── User.java                     # 用户实体
│   │   │           │   ├── WasteCategory.java           # 垃圾分类实体
│   │   │           │   ├── WasteInfo.java               # 垃圾信息实体
│   │   │           │   ├── DisposalRecord.java          # 投放记录实体
│   │   │           │   └── FeedBack.java                # 反馈实体
│   │   │           ├── interceptor/         # 拦截器
│   │   │           │   └── LoginInterceptor.java        # 登录拦截器
│   │   │           └── util/                # 工具类
│   │   │               ├── PasswordUtil.java            # 密码加密工具
│   │   │               └── CaptchaUtil.java             # 验证码工具
│   │   ├── resources/
│   │   │   ├── jdbc.properties              # 数据库配置
│   │   │   └── gms.sql                      # 数据库初始化SQL
│   │   └── webapp/
│   │       ├── admin/                       # 管理员页面
│   │       │   ├── index.html               # 管理员首页
│   │       │   ├── users.html               # 用户管理
│   │       │   ├── waste.html               # 垃圾管理
│   │       │   ├── records.html             # 投放记录管理
│   │       │   ├── feedback.html            # 反馈管理
│   │       │   └── statistics.html          # 数据统计
│   │       ├── css/                         # 样式文件
│   │       │   └── common.css
│   │       ├── js/                          # JavaScript文件
│   │       │   └── common.js
│   │       ├── images/                      # 图片资源
│   │       │   └── waste/                   # 垃圾图片
│   │       ├── login.html                   # 登录页面
│   │       ├── register.html                # 注册页面
│   │       ├── home.html                    # 用户首页
│   │       ├── waste.html                   # 垃圾信息查询
│   │       ├── disposal.html                # 投放记录
│   │       ├── feedback.html                # 反馈建议
│   │       └── profile.html                 # 个人中心
│   └── test/                                # 测试代码
├── pom.xml                                  # Maven配置文件
└── README.md                                # 项目说明文档
```

## 🚀 快速开始

### 环境要求

- JDK 17 或更高版本
- Maven 3.6 或更高版本
- MySQL 5.7 或更高版本
- Tomcat 9.0 或更高版本（或使用IDE内置Tomcat）

### 安装步骤

#### 1. 克隆项目

```bash
git clone <repository-url>
cd Garbage_Management_System
```

#### 2. 数据库配置

1. 创建MySQL数据库：
```sql
CREATE DATABASE gms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 导入数据库表结构：
```bash
# 使用MySQL命令行工具
mysql -u root -p gms < src/main/resources/gms.sql
```

或者直接在MySQL客户端执行 `src/main/resources/gms.sql` 文件中的SQL语句。

3. 修改数据库连接配置：
编辑 `src/main/resources/jdbc.properties` 文件，修改数据库连接信息：
```properties
jdbc.driver=com.mysql.jdbc.Driver
jdbc.url=jdbc:mysql://localhost:3306/gms?useSSL=false&useUnicode=true&characterEncoding=utf8
jdbc.username=root
jdbc.password=your_password
```

#### 3. 准备图片资源

确保以下图片文件已放置在 `src/main/webapp/images/waste/` 目录下：
- `废纸.jpg` - 可回收物分类默认图片
- `电池.jpg` - 有害垃圾分类默认图片
- `香蕉皮.jpg` - 厨余垃圾分类默认图片
- `玻璃.jpg` - 其他垃圾分类默认图片

#### 4. 构建项目

```bash
mvn clean package
```

#### 5. 部署运行

##### 方式一：使用Tomcat服务器

1. 将生成的 `target/Garbage_Management_System.war` 文件复制到Tomcat的 `webapps` 目录
2. 启动Tomcat服务器
3. 访问 `http://localhost:8080/Garbage_Management_System/`

##### 方式二：使用IDE（推荐用于开发）

1. 在IntelliJ IDEA或Eclipse中导入Maven项目
2. 配置Tomcat服务器
3. 直接运行项目

#### 6. 初始管理员账号

系统首次运行后，需要手动创建管理员账号。可以在数据库中执行以下SQL（密码为123456的BCrypt加密值，也可以使用注册功能注册后修改数据库role字段为'admin'）：

```sql
INSERT INTO user (username, password, role, status, create_time) 
VALUES ('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pLU', 'admin', 1, NOW());
```

或者先注册一个普通用户，然后将该用户的 `role` 字段修改为 `'admin'`。

## 📖 使用说明

### 普通用户操作流程

1. **注册账号**：访问注册页面，填写用户名、密码等信息，完成注册
2. **登录系统**：使用注册的账号登录系统
3. **查询垃圾信息**：在"垃圾信息"页面浏览或搜索垃圾分类信息
4. **记录投放**：在"投放记录"页面选择垃圾名称和分类，系统会自动判断分类是否正确
5. **提交反馈**：在"我的建议"页面提交反馈或建议
6. **管理个人信息**：在"个人中心"修改个人信息和密码

### 管理员操作流程

1. **登录管理员账号**：使用管理员账号登录（系统会自动跳转到管理员界面）
2. **用户管理**：在"用户管理"页面查看所有用户，可以启用/禁用用户，重置用户密码
3. **垃圾管理**：在"垃圾管理"页面管理垃圾分类和垃圾信息
4. **投放记录管理**：查看所有用户的投放记录，更新处理状态
5. **反馈管理**：查看和回复用户反馈，更新反馈状态
6. **数据统计**：查看系统的各种统计数据

### 垃圾分类说明

系统支持四种垃圾分类：
- **可回收物**：废纸、废塑料、废金属、废玻璃、废织物等
- **有害垃圾**：废电池、废荧光灯管、废温度计、废药品等
- **厨余垃圾**：菜叶、剩饭、果皮、蛋壳、茶渣、骨头等
- **其他垃圾**：受污染的纸张、塑料袋、破旧陶瓷品等

## 🔐 安全特性

- **密码加密**：使用BCrypt算法对用户密码进行加密存储
- **验证码**：登录和注册页面使用验证码防止恶意操作
- **权限控制**：基于角色的访问控制（RBAC），区分普通用户和管理员
- **登录拦截**：使用拦截器对需要登录的接口进行保护
- **会话管理**：使用HttpSession管理用户登录状态

## 🗄️ 数据库设计

### 主要数据表

1. **user**：用户表
   - 存储用户基本信息、角色、状态等

2. **waste_category**：垃圾分类表
   - 存储垃圾分类信息（可回收物、有害垃圾、厨余垃圾、其他垃圾）

3. **waste_info**：垃圾信息表
   - 存储具体的垃圾信息，包括名称、分类、投放指导、图片URL等

4. **disposal_record**：投放记录表
   - 记录用户的垃圾投放信息，包括用户分类、系统分类、是否正确等

5. **feedback**：反馈表
   - 存储用户的反馈建议和管理员的回复

详细的数据库表结构请参考 `src/main/resources/gms.sql` 文件。

## 🎨 功能特性详解

### 图片自动匹配

系统会根据垃圾所属分类自动匹配默认图片：
- 可回收物 → `/images/waste/废纸.jpg`
- 有害垃圾 → `/images/waste/电池.jpg`
- 厨余垃圾 → `/images/waste/香蕉皮.jpg`
- 其他垃圾 → `/images/waste/玻璃.jpg`

在添加或更新垃圾信息时，如果未提供图片URL，系统会自动根据分类匹配对应的默认图片。

### 数据初始化

系统启动时会自动检查垃圾分类数据，如果数据库中不存在分类数据，会自动初始化四种基本分类。

### 角色权限分离

系统实现了完善的用户角色权限管理：
- 普通用户只能访问用户相关功能页面
- 管理员可以访问所有功能页面
- 前端和后端都进行了权限验证，防止越权访问

## 🐛 常见问题

### 1. 数据库连接失败

**问题**：启动时报数据库连接错误

**解决方案**：
- 检查MySQL服务是否启动
- 检查 `jdbc.properties` 中的数据库连接信息是否正确
- 检查数据库用户是否有相应权限

### 2. 图片不显示

**问题**：垃圾信息页面图片不显示

**解决方案**：
- 检查图片文件是否存在于 `src/main/webapp/images/waste/` 目录
- 检查图片文件名是否与代码中的名称一致
- 检查Tomcat配置，确保静态资源路径正确

### 3. 验证码不显示

**问题**：登录或注册页面验证码不显示

**解决方案**：
- 检查CaptchaController是否正确映射
- 检查浏览器控制台是否有JavaScript错误
- 检查图片路径是否正确

### 4. 管理员权限问题

**问题**：管理员登录后跳转到普通用户页面

**解决方案**：
- 检查数据库中用户的 `role` 字段是否为 `'admin'`
- 检查 `LoginInterceptor` 的权限判断逻辑
- 检查前端 `common.js` 中的权限检查代码

## 📝 开发说明

### 代码规范

- 遵循Java命名规范
- 使用Spring注解进行依赖注入
- 使用MyBatis注解进行数据库操作
- 前端代码使用原生JavaScript，避免引入过多框架

### 扩展开发

如需添加新功能，建议遵循以下步骤：
1. 在 `domain` 包中添加实体类
2. 在 `dao` 包中添加数据访问接口
3. 在 `service` 包中添加服务接口和实现
4. 在 `controller` 包中添加控制器
5. 在前端添加相应的HTML页面和JavaScript逻辑

## 📄 许可证

本项目仅供学习和研究使用。

## 👥 贡献

欢迎提交Issue和Pull Request来帮助改进项目。

## 📧 联系方式

如有问题或建议，请通过Issue反馈。

---

**注意**：本项目是一个教学示例项目，在实际生产环境中使用前，请确保：
1. 加强安全性配置
2. 完善错误处理机制
3. 添加日志记录功能
4. 进行充分的测试
5. 遵循相关法律法规

