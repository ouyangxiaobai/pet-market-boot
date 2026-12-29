# 宠物在线商城与订单管理系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/55369) · [GitHub](https://github.com/ouyangxiaobai/pet-market-boot) · [Gitee](https://gitee.com/asdfasdasdfe/pet-market-boot)

前台按分类展示宠物及用品，可从列表查看图文详情。后台通过 PetGoodsController 维护商品，通过 OrderController 处理订单，角色和菜单配置决定管理端可用功能。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 商城首页

![商城首页](docs/1.png)

### 商品列表

![商品列表](docs/2.png)

### 图文详情

![图文详情](docs/3.png)

### 订单列表

![订单列表](docs/4.png)

### 后台商品维护

![后台商品维护](docs/5.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 23 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE db_pet_store_manager CHARACTER SET utf8mb4;
USE db_pet_store_manager;
SOURCE schema.sql;
~~~

## 部署应用

使用 JDK 8 和 Maven，在 [开发配置](src/main/resources/application-dev.properties) 设置本地数据库，创建可写的 local/photos 与 local/backup 目录。在项目根目录运行 `mvn spring-boot:run`，默认端口 8081，启动类为 com.yuanlrc.base.App。

**授权与隐私**　原项目的订单校验会使用订单号、手机号和设备 MAC 地址，向外部服务发送验证请求。验证请求改为 HTTPS，未验证原服务是否支持，无法连接时请联系服务提供方。原有验证逻辑保留，密钥改从 OA_AUTH_KEY 环境变量读取，需取得服务提供方授权并配置合法密钥。请在隔离环境中阅读代码，不要提交真实个人信息。 初始化配置中会检查既有授权记录，请使用独立空库。

请勿将本机数据库口令提交到仓库。

## 功能检查

在已授权环境中新增测试商品，检查前台图片与价格。使用虚构订单查看后台状态变化，避免触发真实交易。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
