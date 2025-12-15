package org;
import java.util.Random;
import java.util.Scanner;
import org.State.HandState;
import org.State.HandStateFactory;

public class Strategy {
        // [模式: Strategy] 出拳策略接口
        interface MoveStrategy {
            HandState generateMove();

            // 默认实现：接收对手出拳的通知（策略可选择记录/学习）
            default void observeOpponentMove(HandState move) {}
        }
        
        // 具体策略：随机出拳
        static class RandomStrategy implements MoveStrategy {
            private final Random random = new Random();
        
            @Override
            public HandState generateMove() {
                int choice = random.nextInt(3);
                switch (choice) {
                    case 0: return HandStateFactory.getHandState("rock");
                    case 1: return HandStateFactory.getHandState("paper");
                    default: return HandStateFactory.getHandState("scissors");
                }
            }
        }
        
        // 智能策略：根据对手历史出拳概率估计期望收益，选择期望收益最大的手势
        static class IntelligentStrategy implements MoveStrategy {
            private int rockCount = 1; // 拉普拉斯平滑，避免除以0
            private int paperCount = 1;
            private int scissorsCount = 1;
            @Override
            public HandState generateMove() {
                int total = rockCount + paperCount + scissorsCount;
                double pRock = (double) rockCount / total;
                double pPaper = (double) paperCount / total;
                double pScissors = (double) scissorsCount / total;

                // 期望收益计算: 胜=+1, 平=0, 负=-1
                double expRock = 0 * pRock + (-1) * pPaper + 1 * pScissors;
                double expPaper = 1 * pRock + 0 * pPaper + (-1) * pScissors;
                double expScissors = (-1) * pRock + 1 * pPaper + 0 * pScissors;

                // 选择期望收益最大的动作；若有平局则选择针对最可能对手的反制
                if (expRock > expPaper && expRock > expScissors) return HandStateFactory.getHandState("rock");
                if (expPaper > expRock && expPaper > expScissors) return HandStateFactory.getHandState("paper");
                if (expScissors > expRock && expScissors > expPaper) return HandStateFactory.getHandState("scissors");

                // 平局或无法区分时，反制最可能的对手出拳
                if (pRock >= pPaper && pRock >= pScissors) return HandStateFactory.getHandState("paper");
                if (pPaper >= pRock && pPaper >= pScissors) return HandStateFactory.getHandState("scissors");
                return HandStateFactory.getHandState("rock");
            }

            @Override
            public void observeOpponentMove(HandState move) {
                String name = move.getName();
                if ("石头".equals(name)) rockCount++;
                else if ("布".equals(name)) paperCount++;
                else if ("剪刀".equals(name)) scissorsCount++;
            }
        }
        
        // 具体策略：总是出石头（笨蛋电脑）
        static class AlwaysRockStrategy implements MoveStrategy {
            @Override
            public HandState generateMove() {
                return HandStateFactory.getHandState("rock");
            }
        }
        
        
        
        //  具体策略：总是出布（笨蛋电脑）
        static class AlwaysPaperStrategy implements MoveStrategy {
            @Override
            public HandState generateMove() {
                return HandStateFactory.getHandState("paper");
            }
        }

        //  具体策略：总是出剪刀（笨蛋电脑）
        static class AlwaysScissorsStrategy implements MoveStrategy {       
            @Override
            public HandState generateMove() {
                return HandStateFactory.getHandState("scissors");
            }
        }

        // 具体策略：人类控制输入
        static class HumanStrategy implements MoveStrategy {
            private final Scanner scanner;
            // 通过构造函数传入共享的Scanner
            public HumanStrategy(Scanner scanner) {
                this.scanner = scanner;
            }
        
            @Override
            public HandState generateMove() {
                System.out.print("请输入出拳 (1.石头 2.布 3.剪刀): ");
                String input = scanner.next();
                if ("1".equals(input)) return HandStateFactory.getHandState("rock");
                if ("2".equals(input)) return HandStateFactory.getHandState("paper");
                if ("3".equals(input)) return HandStateFactory.getHandState("scissors");
                System.out.println("输入错误，重新输入。");
                return generateMove();
            }
        }
        
}


