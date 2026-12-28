# 中国象棋 ICCS 坐标转中文记谱法

> Java 实现的中国象棋 ICCS 坐标 → 中文记谱法转换器，支持 FEN 棋盘导入、红黑双方走法、同列叠子与双列叠兵/叠卒记谱。

![Java](https://img.shields.io/badge/Java-8%2B-orange)
![License](https://img.shields.io/badge/License-MIT-blue)
![Dependencies](https://img.shields.io/badge/Dependencies-none-brightgreen)

---

## 目录

- [特性](#特性)
- [环境要求](#环境要求)
- [快速开始](#快速开始)
- [使用示例](#使用示例)
- [API 说明](#api-说明)
- [坐标约定](#坐标约定)
- [记谱规则](#记谱规则)
- [目录结构](#目录结构)
- [注意事项](#注意事项)
- [许可证](#许可证)
- [贡献](#贡献)
- [致谢](#致谢)

---

## 特性

- ✅ ICCS 四字符坐标转中文记谱法，如 `h2e2` → `炮二平五`
- ✅ 支持红黑双方，自动识别走子方棋子
- ✅ 支持 FEN 导入棋盘（兼容压缩/解压格式）
- ✅ 支持同列叠子：`前/后`、`前/中/后`、`前/二/三/四/后`
- ✅ 支持双列叠兵/叠卒简写，如 `前七平六`
- ✅ 支持相/仕、象/士同列叠子的进退区分
- ✅ 纯 Java 实现，无第三方依赖
- ✅ 单文件核心类，易于嵌入现有项目

---

## 环境要求

- **JDK**：8 及以上
- **依赖**：无第三方依赖

---

## 快速开始

### 1. 获取代码

```bash
git clone https://github.com/yourname/xiangqi-iccs-to-notation.git
cd xiangqi-iccs-to-notation
```

### 2. 编译

```bash
javac Shuzuzhuanqipu.java
```

### 3. 运行示例

```bash
java Shuzuzhuanqipu
```

启动后按提示输入 ICCS 坐标：

```text
请输入iccs坐标:
h2e2
输出(中文记谱法): 炮二平五
```

---

## 使用示例

### 示例一：FEN 导入 + ICCS 转换

```java
Shuzuzhuanqipu chess = new Shuzuzhuanqipu();

// 导入初始局面 FEN
chess.jiemianfen("rnbakabnr/9/1c5c1/p1p1p1p1p/9/9/P1P1P1P1P/1C5C1/9/RNBAKABNR w - - 0 1");

// ICCS 坐标转中文记谱法
String notation = chess.erweisuoyinzuobiao("h2e2");
System.out.println(notation); // 炮二平五
```

### 示例二：连续走子

```java
Shuzuzhuanqipu chess = new Shuzuzhuanqipu();
chess.jiemianfen("rnbakabnr/9/1c5c1/p1p1p1p1p/9/9/P1P1P1P1P/1C5C1/9/RNBAKABNR w - - 0 1");

String[] moves = {"h2e2", "h9g7", "h0g2", "i9h9"};
for (String move : moves) {
    String notation = chess.erweisuoyinzuobiao(move);
    System.out.println(move + " -> " + notation);
}
```

输出：

```text
h2e2 -> 炮二平五
h9g7 -> 马8进7
h0g2 -> 马二进三
i9h9 -> 车9平8
```

### 示例三：查看棋盘

```java
chess.biabli();
```

输出：

```text
==中国象棋(索引 => 记谱法)==
  ０ １ ２ ３ ４ ５ ６ ７ ８
0 车 马 象 士 将 士 象 马 车
1 ． ． ． ． ． ． ． ． ．
2 ． 砲 ． ． ． ． ． 砲 ．
...
```

---

## API 说明

### 核心类：`Shuzuzhuanqipu`

| 方法 | 说明 |
|------|------|
| `jiemianfen(String fen)` | 导入 FEN 到棋盘，自动解压并整理棋子字符 |
| `erweisuoyinzuobiao(String iccs)` | **核心方法**：ICCS 坐标转中文记谱法，同时更新棋盘 |
| `biabli()` | 打印当前棋盘 |
| `qingkongqipan()` | 清空棋盘 |
| `baifangqizi()` | 摆放初始棋子（测试用） |
| `yasuodaoru(String fen)` | 导入 FEN（支持压缩格式） |
| `fendaoru(String fen)` | 导入解压后的 FEN |

### 辅助类：`Shuzuzhuanguojixiangqi`

| 方法 | 说明 |
|------|------|
| `erweizhuanguoxiang(int x, int y, int tox, int toy)` | 二维数组坐标转 ICCS 坐标 |
| `guoxiangzhuanerweishuzu(String iccs)` | ICCS 坐标转二维数组坐标 |
| `shuzuzhuanhuanzuobiao(int x, int y)` | 单个坐标转换 |
| `guoxiangzhuanshuzu(char x, char y)` | 单个 ICCS 坐标转换 |

---

## 坐标约定

### ICCS 坐标

ICCS（International Chinese Chess System）坐标由四字符组成：`起点列 + 起点行 + 终点列 + 终点行`。

- **列**：`a` ~ `i`，对应红方九路到一路（从左到右）
- **行**：`0` ~ `9`，`0` 为红方底线，`9` 为黑方底线

示例：`h2e2` 表示起点 `h2`，终点 `e2`。

### 二维数组坐标

内部使用 `arr[10][9]`：

- `arr[0]` 为黑方底线，`arr[9]` 为红方底线
- `arr[x][0]` 为红方九路（黑方 1 路），`arr[x][8]` 为红方一路（黑方 9 路）

### 映射关系

| 二维数组 | ICCS | 红方记谱 | 黑方记谱 |
|----------|------|----------|----------|
| `x=9, y=0` | `a0` | 九路 | 1 路 |
| `x=9, y=8` | `i0` | 一路 | 9 路 |
| `x=0, y=0` | `a9` | 九路 | 1 路 |
| `x=0, y=8` | `i9` | 一路 | 9 路 |

---

## 记谱规则

### 普通走法

`棋子 + 起点列 + 进/退/平 + 终点`

- 车、炮、兵、帅、将：进退写步数，平写终点列
- 马、相、仕、象、士：进退写终点列，无平
- 红方列用中文数字（一~九），黑方列用阿拉伯数字（1~9）

示例：

| ICCS | 中文记谱 |
|------|----------|
| `h2e2` | 炮二平五 |
| `h9g7` | 马8进7 |
| `a0a1` | 车九进一 |
| `e0e1` | 帅五进一 |

### 同列叠子

当同列存在多个相同棋子时，用 `前/后` 区分：

| 叠子数量 | 表示方式 |
|----------|----------|
| 2 个 | `前/后` |
| 3 个 | `前/中/后` |
| 4 个 | `前/二/三/后` |
| 5 个 | `前/二/三/四/后` |

示例：

- `前兵七进一`
- `后车九平八`
- `中卒5进1`

### 双列叠兵/叠卒

当左右两列同时存在叠兵/叠卒时，使用简写：

- 红方：`前七平六`
- 黑方：`前3平4`

### 相/仕、象/士同列叠子

同列两个相/仕或象/士时，进/退方向已能区分前一个还是后一个，不再加 `前/后`：

- `仕六退五`
- `士4进5`

---

## 目录结构

```text
.
└── Shuzuzhuanqipu.java    # 核心类 + 辅助类（单文件）
```

> `Shuzuzhuanguojixiangqi` 已作为非 public 类内嵌在 `Shuzuzhuanqipu.java` 末尾，单文件即可编译运行。

---

## 注意事项

1. **输入合法性**：`erweisuoyinzuobiao()` 会校验 ICCS 长度与坐标范围，但**不校验走法是否合法**（如起点是否有棋子、是否符合棋子走法）。非法输入可能返回 `null`，且会执行 `yidong()` 更新棋盘。建议在调用前做走法合法性校验。
2. **FEN 格式**：支持标准中国象棋 FEN，如 `rnbakabnr/9/1c5c1/p1p1p1p1p/9/9/P1P1P1P1P/1C5C1/9/RNBAKABNR w - - 0 1`，也支持压缩格式（数字表示连续空格）。
3. **红黑炮字符**：主流程中红炮为 `"炮"`，黑炮为 `"砲"`；`baifangqizi()` 为测试方法，字符与主流程相反，不影响主流程使用。
4. **棋盘状态**：每次调用 `erweisuoyinzuobiao()` 会自动更新棋盘，连续调用即可模拟对局。

---

## 许可证

本项目采用 [MIT License](LICENSE) 开源。

---

## 贡献

欢迎提交 Issue 和 Pull Request。

如果发现记谱规则与实际棋谱不一致，请提供：

- FEN 局面
- ICCS 坐标
- 期望的中文记谱
- 实际输出

---

## 致谢

感谢所有为中国象棋记谱规则整理与开源工具做出贡献的开发者。
