# 单商户商城与多端购物系统

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/60399) · [GitHub](https://github.com/ouyangxiaobai/linjiashop-multiclient) · [Gitee](https://gitee.com/asdfasdasdfe/linjiashop-multiclient)

工程包含管理接口、移动端接口与共享核心模块。客户端分为 PC 管理端、移动网页、微信小程序和 uni-app，调试时可先选其中一个。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 经营看板

![经营看板](docs/1.jpg)

### 后台列表

![后台列表](docs/2.jpg)

### 商品维护

![商品维护](docs/3.jpg)

### 管理查询

![管理查询](docs/4.jpg)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 36 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE linjiashop CHARACTER SET utf8mb4;
USE linjiashop;
SOURCE schema.sql;
~~~

## 部署应用

使用 JDK 8 和 Maven 导入 [父工程](pom.xml)，分别检查两个 API 模块的 src/main/resources/application-dev.properties，设置数据库及独立端口。用 dev 配置启动 AdminApiApplication 和 MobileApiApplication。

在 [管理端](admin/package.json) 或 [移动网页](mobile/package.json) 目录执行 `npm install` 和 `npm run dev`。[微信端](wxapp/package.json) 使用 `npm run dev:wx`。uniapp 目录可导入 HBuilderX。核对请求地址与 /api 前缀，微信和支付功能需自备测试配置。 原有的固定初始口令已改用随机值，请在本地为测试账号配置独立口令后再验证登录。

请勿将本机数据库口令提交到仓库。

## 功能检查

先在后台创建分类和测试商品，再从移动端查找并加入购物车。对照后台库存与商品价格，跳过真实支付。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
