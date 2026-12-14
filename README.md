# 📚 Java 学习笔记：算法题解 + 图形界面项目 + 面向对象练习

大学期间的 **Java** 学习记录，包含洛谷 / 蓝桥杯题解、基础算法实现、Swing 图形界面项目和面向对象练习。
代码均带中文注释，记录了我在做题和做项目时的思路，欢迎指点交流。

> 📝 同步整理的题解博客见 CSDN：https://blog.csdn.net/2602_96488057?spm=1000.2115.3001.5343

## 🗂️ 目录导航（`src/`）

### 一、算法与题解

|目录|内容|关键点|
|-|-|-|
|[`Luogu/`](src/Luogu)|洛谷 / 蓝桥杯题目的 Java 解法，含蓝桥初赛题「故障巡线机器人」等|输入处理、数组、边界情况分析|
|[`Array/`](src/Array)|手写 `ArrayList`、动态数组，以及冒泡 / 选择 / 插入排序|数组扩容、排序思想|

### 二、Swing 图形界面项目

|目录|内容|关键点|
|-|-|-|
|[`Game/`](src/Game)|棋类小游戏：界面（`GameUI`）、棋盘面板（`GamePanel`）、鼠标监听（`GameListener`）、棋子（`Chess`）|事件监听、棋盘重绘、界面 / 面板 / 监听分离|
|[`DrawToolone/`](src/DrawToolone) \~ [`Drawtoolsix/`](src/Drawtoolsix)|画图板，从 v1 逐步迭代到 v6：按钮功能 → 直线拖拽效果 → 用 `Shapes` 保存图形并在 `MPanel` 中重绘|迭代开发、重写 `paint` 方法、对象封装|
|[`Ramdon/`](src/Ramdon)|在画图板基础上绘制谢尔宾斯基三角（分形）|分形绘制、绘制冲突处理|
|[`jh/logln0708/`](src/jh/logln0708)|登录界面与按钮事件|布局管理、按钮监听|

### 三、面向对象练习

|目录|内容|
|-|-|
|[`Jicheng01/`](src/Jicheng01)|继承：铅笔（父类）与圆珠笔（子类）|
|[`Jicheng02/`](src/Jicheng02)|继承：`Animal` → `Cat` / `Dog` / `Bird`，由 `Manage` 统一管理|
|[`jh/oop\*/`](src/jh)|学生、科目、地铁等对象建模练习|
|[`jh/game/`](src/jh/game)|游戏角色类（后羿、亚瑟）与管理类|

## 🔖 文件命名约定

`Main` + `月日` + `序号`，例如 `Main07211.java` 表示 7 月 21 日的第 1 道题，方便按时间回顾进度。

## ▶️ 如何运行

1. 安装 JDK（建议 8 及以上）。
2. 克隆仓库：`git clone https://github.com/leejh2008/lanqiao-csdn-programm.git`
3. 用 IntelliJ IDEA 打开，将 `src` 设为源码目录，运行对应类的 `main` 方法。
4. 提交到在线评测（洛谷 / 蓝桥云课）时，需要把类名改为 `Main`，并去掉 `package` 声明。

## 🎯 我在这里练到了什么

* 用 Java 解决算法题的基本功：输入输出、数组、排序、边界情况
* 面向对象三大特性：封装、继承、多态
* Swing 事件驱动编程：从零做出可交互的小游戏与画图工具
* 养成写注释、写笔记的习惯

## 📮 联系

* GitHub：[@leejh2008](https://github.com/leejh2008)
* 邮箱：lijinhong2008@outlook.com

