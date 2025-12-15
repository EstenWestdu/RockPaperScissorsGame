package org;
import java.util.Scanner;
import org.State.HandState;
import org.State.Result;
import org.Factory.PlayerFactory;
import org.Factory.Player;
class GameManager {
    // 1. 私有静态实例
    private static GameManager instance = new GameManager();

    // 2. 私有构造函数
    private GameManager() {}

    // 3. 公共静态访问点
    public static GameManager getInstance() {
        return instance;
    }

    public void playGame(int rounds, Scanner scanner) {
        System.out.println("====== 游戏开始 ======");
        
        System.out.println("请选择电脑难度: 1. 随机  2. 只出石头 3. 只出布 4. 只出剪刀 5. 智能");
        System.out.print("输入 1, 2, 3, 4, 5: ");
        String choice = scanner.next();
        String computerType = "computer_random";
        if ("1".equals(choice));
        else if ("2".equals(choice)) {
            computerType = "computer_rock";
        } else if ("3".equals(choice)) {
            computerType = "computer_paper";
        } else if ("4".equals(choice)) {
            computerType = "computer_scissors";
        } else if ("5".equals(choice)) {
            computerType = "computer_intelligent";
        }
        else{
            System.out.println("输入错误，默认选择随机电脑。");
            computerType = "computer_rando";
        }
        // 使用工厂创建普通玩家和电脑玩家
        Player p1 = PlayerFactory.createPlayer("human", "玩家A", scanner);
        Player p2 = PlayerFactory.createPlayer(computerType, "电脑B", scanner);

        int p1Score = 0;
        int p2Score = 0;

        for (int i = 1; i <= rounds; i++) {
            System.out.println("\n--- 第 " + i + " 回合 ---");
            
            // 策略模式：生成出拳
            HandState h1 = p1.makeMove();
            HandState h2 = p2.makeMove();

            System.out.println(p1.getName() + " 出了: " + h1.getName());
            System.out.println(p2.getName() + " 出了: " + h2.getName());

            // 状态模式：双分派判定
            // 返回的是 h1(人类玩家) 的胜负结果
            Result result = h2.compete(h1);

            if (result == Result.WIN) {
                System.out.println("结果: " + p1.getName() + " 获胜!");
                p1Score++;
            } else if (result == Result.LOSE) {
                System.out.println("结果: " + p2.getName() + " 获胜!");
                p2Score++;
            } else {
                System.out.println("结果: 平局!");
            }

            // 将本回合的出拳结果通知给双方策略（智能策略可基于此学习）
            p1.observeOpponentMove(h2);
            p2.observeOpponentMove(h1);
        }
        
        System.out.println("\n====== 最终比分 ======");
        System.out.println(p1.getName() + ": " + p1Score);
        System.out.println(p2.getName() + ": " + p2Score);
    }
}

// 主入口
class RockPaperScissorsGame {
    public static void main(String[] args) {
         try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("请输入游戏局数！");
            int rounds = scanner.nextInt();
            
            // 将scanner传递给GameManager
            GameManager.getInstance().playGame(rounds, scanner);
        }  // 自动关闭scanner
    }
}
