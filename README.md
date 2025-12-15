# 石头剪刀布游戏 (Rock Paper Scissors Game)

一个展示**多种设计模式**和**博弈论**的Java交互式游戏项目。

---

##  项目亮点

### 1. **多种设计模式的综合应用**

####  **策略模式 (Strategy Pattern)**
- **位置**: Strategy.java 中的 MoveStrategy 接口及其实现
- **亮点**:
  - 定义了多种出拳策略族：RandomStrategy（随机）、AlwaysRockStrategy（固定石头）、HumanStrategy（人工输入）、IntelligentStrategy（AI 智能）
  - 策略可动态切换，无需修改 Player 类
  - 新增策略只需实现接口，符合**开闭原则**

####  **工厂模式 (Factory Pattern)**
- **位置**: Factory.java 中的 PlayerFactory
- **亮点**:
  - 统一生成不同类型玩家（人类、随机电脑、固定电脑、智能电脑）
  - 隔离对象创建逻辑，客户端无需关心内部细节
  - 易于扩展新的玩家类型（如多人游戏）

####  **状态模式 (State Pattern)**
- **位置**: `State.java` 中的 `HandState` 接口及其实现（Rock、Paper、Scissors）
- **亮点**:
  - 采用**双分派**技术消除复杂的 if-else 判断
  - 每个状态对象代表一个出拳方式，包含其与其他状态的对比逻辑
  - 例：`Rock.compete(Paper)`  调用 `Paper.competeWithRock()`  返回石头输的结果
  - 代码优雅易维护，逻辑清晰

####  **享元模式 (Flyweight Pattern)**
- **位置**: `State.java` 中的 `HandGesture` 枚举和 `HandStateFactory`
- **亮点**:
  - 将手势对象设计为枚举，实现共享以减少内存占用
  - 通过工厂统一获取手势对象，避免重复创建实例
  - 易于扩展新手势，只需在枚举中添加新值
  - 统一获取方法 `getHandState(String type)`，避免多个相似的方法

####  **单例模式 (Singleton Pattern)**
- **位置**: RockPaperScissorsGame.java 中的 GameManager
- **亮点**:
  - 使用私有构造函数 + 静态实例确保全局唯一的游戏管理器
  - 保证游戏状态的一致性

---

### 2. **博弈论的智能策略**

####  **IntelligentStrategy - 期望收益最大化**

算法核心思想：
1. 跟踪对手历史出拳频率 (石头/布/剪刀各出现多少次)
2. 估计对手下一步的概率分布
3. 针对每个可能的出拳计算期望收益：
   - 胜利 = +1，平局 = 0，失败 = -1
4. 选择期望收益最大的出拳
5. 若期望值相同，反制对手最常出的手势

**期望收益公式**:
- E(出石头) = 0P(对手石头) + 1P(对手剪刀) - 1P(对手布)
- E(出布) = 1P(对手石头) + 0P(对手布) - 1P(对手剪刀)
- E(出剪刀) = 1P(对手布) + 0P(对手剪刀) - 1P(对手石头)

**特点**:
-  初期随机（拉普拉斯平滑），逐渐学习对手规律
-  越打越强，自适应对手策略
-  面对固定策略时会逐渐压制（如只出石头的对手）

---

### 3. **可观察的策略学习机制**

- **`observeOpponentMove()` 方法**: 在每个回合后，游戏通知双方策略对手的出拳
- **策略可选择学习或忽略**: 
  - IntelligentStrategy 记录历史以调整决策
  - RandomStrategy 直接忽略，保持随机性
- 这种**观察者通知**机制解耦了游戏逻辑和策略学习

---

### 4. **灵活的游戏配置**

用户可在启动时选择：
1. **游戏局数**: 任意正整数
2. **电脑难度**:
   - `1 - 随机电脑    （无策略，完全随机）`
   - `2 - 石头电脑    （固定出石头）`
   - `3 - 纯布电脑    （固定出布）`
   - `4 - 剪刀电脑    （固定出剪刀）`
   - `5 - 智能电脑    （自适应学习，最强）`

---

### 5. **资源管理和代码质量**
- 使用 try-with-resources 自动关闭 Scanner，防止资源泄漏
- 代码注释清晰，设计模式应用合理
- 遵循 Java 命名规范和最佳实践

####  **双分派在 State 模式中的应用**
```java
h1.compete(h2) 
   (h1 分派)
h2.competeWithX()  // X 是 h1 的类型
   (h2 分派)
```

避免大量的 if-else 判断，代码更简明

####  **策略接口的默认实现**
```java
interface MoveStrategy {  
    HandState generateMove();  
    default void observeOpponentMove(HandState move) {}  
}   
```
新策略无需实现学习方法，降低耦合度  

---

##  项目结构

```
SCPgame/
 README.md                          # 项目说明文档
 src/org/
    RockPaperScissorsGame.java     # 游戏主入口 + GameManager (单例 + 游戏逻辑)
    Factory.java                   # 工厂模式：Player + PlayerFactory
    Strategy.java                  # 策略模式：MoveStrategy + 多种实现
       RandomStrategy             # 随机策略
       AlwaysRockStrategy         # 固定石头
       AlwaysPaperStrategy        # 固定布
       AlwaysScissorsStrategy     # 固定剪刀
       IntelligentStrategy        #  AI 智能策略（期望收益最大化）
       HumanStrategy              # 人类输入
    State.java                     # 状态模式 + 享元模式：HandState接口、HandGesture枚举、HandStateFactory
 bin/                               # 编译输出目录
 lib/                               # 依赖库目录（暂无外部依赖）
```
---

##  设计模式学习价值

| 模式 | 应用位置 | 解决问题 | 学习点 |
|------|---------|---------|--------|
| **策略模式** | Strategy.java | 多种算法族的切换 | 接口设计、开闭原则 |
| **工厂模式** | Factory.java | 对象创建的统一管理 | 工厂方法、依赖注入 |
| **状态模式** | State.java | 状态转移逻辑的模块化 | 双分派、多态 |
| **享元模式** | State.java | 共享对象以减少内存使用 | 对象池、枚举应用 |
| **单例模式** | GameManager | 全局唯一实例 | 线程安全、懒加载 |

---

##  测试策略

### 建议测试场景
1. **人 vs 随机电脑** - 验证基本游戏逻辑
2. **人 vs 固定电脑** - 验证对称策略的胜负判定
3. **人 vs 智能电脑** - 观察 AI 的学习过程：
   - 开局阶段：AI 出拳较随机
   - 中局阶段：AI 开始识别人类规律
   - 后局阶段：AI 针对人类策略逐渐压制

### 期望结果
- 长局数对阵智能电脑，人类方往往处于劣势（智能策略逐渐适应）

---

##  未来扩展方向

1. **强化学习升级** - 用 Q-Learning 替代期望收益计算
2. **多人对战** - 支持 3 人及以上同时游戏
3. **持久化存储** - 保存游戏记录和统计数据
4. **GUI 界面** - 用 Swing 或 JavaFX 替代控制台
5. **网络对战** - 支持远程玩家连接

---

##  许可证

此项目仅供学习之用。

---

**作者**: Java 设计模式学习项目  
**更新时间**: 2025年12月15日  
**难度**:  (中等)
