<div align="center">
  <img src="assets/banner.svg" alt="Java Study Routine" width="100%">
</div>

<div align="center">

![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-22d3ee?style=flat-square)
![Luogu](https://img.shields.io/badge/洛谷-43_题-0ea5e9?style=flat-square)
![Lanqiao](https://img.shields.io/badge/蓝桥杯-6_题-0891b2?style=flat-square)
![last commit](https://img.shields.io/github/last-commit/leejh2008/Java-study-routine?style=flat-square&color=38bdf8)

</div>

从第一条 `System.out.println` 写起，一路到能联网对战的五子棋。
这里面是学 Java 这段时间的全部代码：算法题解、Swing 图形界面、面向对象练习。**全部带中文注释**，记的是当时怎么想的。

<br>

## 📊 一眼看过去

<table>
  <tr>
    <td align="center" width="25%">
      <h2>117</h2>
      <sub>Java 源文件</sub>
    </td>
    <td align="center" width="25%">
      <h2>7470</h2>
      <sub>代码行数</sub>
    </td>
    <td align="center" width="25%">
      <h2>49</h2>
      <sub>算法题解</sub>
    </td>
    <td align="center" width="25%">
      <h2>25</h2>
      <sub>包 / 模块</sub>
    </td>
  </tr>
</table>

<br>

## 🗂 目录导航

### 一 · 算法与题解

| 目录 | 内容 | 用到了什么 |
| :-- | :-- | :-- |
| [`Luogu/`](src/Luogu) | 洛谷题解 43 道：P1614 爱与愁的心痛、P1217 回文质数、P3613、P5738 歌唱比赛…… | 输入处理、数组、排序、质数筛、回文判定 |
| [`lanqiao/`](src/lanqiao) | 蓝桥题解 6 道：故障巡线机器人、学院门禁码计数、冰雹数 | 模拟、位运算、大数处理 |
| [`Array/`](src/Array) | 手写 `ArrayList`（含 2 倍扩容）、冒泡 / 选择 / 插入排序 | 数组扩容、`System.arraycopy`、排序思想 |

### 二 · Swing 图形界面

| 目录 | 内容 | 用到了什么 |
| :-- | :-- | :-- |
| [`GameOnline/`](src/GameOnline) | **五子棋联网对战**：内置 HTTP 服务 + Canvas 网页端 + AI 提示 + 计时 | 见下方详解 |
| [`GameSweeper/`](src/GameSweeper) | **扫雷**，18×18 雷区，单类 `JPanel` 实现 | 二维数组、鼠标坐标换算、递归展开 |
| [`DrawToolone/`](src/DrawToolone) ~ [`Drawtoolsix/`](src/Drawtoolsix) | **画图板 v1 → v6** 的完整迭代过程 | 重写 `paint`、`Graphics` 绘制、对象封装 |
| [`Ramdon/`](src/Ramdon) | 在画图板基础上画谢尔宾斯基三角 | 分形递归、绘制冲突处理 |
| [`Game/`](src/Game) | 单机双人五子棋（联网版的前身） | 事件监听、棋盘重绘、界面/面板/监听分离 |
| [`jh/logln0708/`](src/jh/logln0708) | 登录界面 + 按钮事件 | 布局管理、`ActionListener` |

### 三 · 面向对象与数据结构

| 目录 | 内容 | 用到了什么 |
| :-- | :-- | :-- |
| [`Jicheng01/`](src/Jicheng01) | 继承练习：铅笔（父类）与圆珠笔（子类） | `extends`、方法重写 |
| [`Jicheng02/`](src/Jicheng02) | `Animal` → `Cat` / `Dog` / `Bird`，由 `Manage` 统一管理 | 多态、向上转型 |
| [`Linklist/`](src/Linklist) · [`linklist2/`](src/linklist2) | 单链表的增删查改 | 节点结构、指针操作 |
| [`Queue/`](src/Queue) · [`Stack/`](src/Stack) | 链式队列、链式栈 | 链表复用、FIFO / LIFO |
| [`HashMap/`](src/HashMap) | `HashMap` 用法 + 超市收银小案例 | 键值存储、增强 for |
| [`jh/`](src/jh) | 学生、科目、地铁、游戏角色等建模练习 | 封装、构造方法、对象数组 |

<br>

## 🔍 三个能拿出来看的东西

<table>
<tr>
<td width="50%" valign="top">

### 💣 扫雷 `GameSweeper`

18×18 网格，图片资源走 `res/`。
单类 `JPanel` 里把「数据 — 状态 — 渲染 — 交互」分开：雷区用二维数组存，可见状态和真实雷区解耦，右键标旗、左键递归展开。

</td>
<td width="50%" valign="top">

### 🎨 画图板 v1 → v6

不是一步写完的，是**六次迭代**留下的完整轨迹：
按钮功能 → 直线拖拽效果 → 用 `Shapes` 保存图形 → 在 `MPanel` 里统一重绘。
能直接看出「为什么要抽象出图形对象」这件事。

</td>
</tr>
</table>

### 🌐 五子棋联网对战 `GameOnline`

原版是两个人围着一台电脑轮流点。改成了一个**发网址就能玩**的版本：

| 特性 | 怎么做的 |
| :-- | :-- |
| 不加任何依赖 | 用 JDK 自带的 `com.sun.net.httpserver.HttpServer`，在游戏进程里起一个迷你网站 |
| 手机浏览器直接下 | 棋盘渲染成 HTML5 Canvas 页面，对方打开链接即可，不装 Java |
| 实时同步 | 短轮询 `/state` 每 500ms 拉一次棋局快照；落子后立刻补一次请求，延迟接近 0 |
| 跨外网 | 配合 `cloudflared` 免费快速隧道，本机 8080 映射成公网 `https://xxx.trycloudflare.com` |
| AI 提示 | 点一次算一次，且需对方同意，避免变成「开挂」 |
| 计时 | 双方都能看到本步已用时间和上一步耗时 |
| 功能对等 | 开始、悔棋、认输、复盘、提示，网页端一个不少 |

> 规则判定全部放在 Java 侧，网页端只做展示和输入，避免两端逻辑不一致。

<br>

## 🔖 文件命名约定

`Main` + 月日 + 序号，比如 `Main11201.java` = 11 月 20 日第 1 题。

一开始按这规矩命名是为了按时间回顾进度，后来发现好处是**翻文件就能看见自己哪天在干什么**。

<br>

## ▶️ 怎么跑

```bash
git clone https://github.com/leejh2008/Java-study-routine.git
```

1. 装 JDK 8 或以上
2. 用 IntelliJ IDEA 打开，把 `src` 标记为源码目录
3. 找到类里的 `main` 方法直接运行（Swing 项目会弹窗）

> ⚠️ 提交到洛谷 / 蓝桥云课之前：**删掉 `package` 语句**，把主类改名成 `Main`。
> 本地跑得好好的、交上去却报「找不到主类」，基本都是这两条没改。

<br>

## 📮

- GitHub：[@leejh2008](https://github.com/leejh2008)
- 题解博客：[@2602_96488057](https://blog.csdn.net/2602_96488057)
- 邮箱：lijinhong2008@outlook.com

<div align="center">
  <sub>代码写得慢，但每一行都自己敲过。</sub>
</div>
