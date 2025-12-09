package org;

import org.State.HandState;
import org.Strategy.AlwaysRockStrategy;
import org.Strategy.HumanStrategy;
import org.Strategy.MoveStrategy;
import org.Strategy.RandomStrategy;
import java.util.Scanner;

public class Factory {
    static class Player {
        private String name;
        private MoveStrategy strategy;

        public Player(String name, MoveStrategy strategy) {
            this.name = name;
            this.strategy = strategy;
        }

        public String getName() {
            return name;
        }

        public HandState makeMove() {
            return strategy.generateMove();
        }

        // 将对手出拳通知给底层策略（策略可选择记录或忽略）
        public void observeOpponentMove(HandState move) {
            strategy.observeOpponentMove(move);
        }
    }

    // [模式: Factory] 玩家工厂
    static class PlayerFactory {
        public static Player createPlayer(String type, String name, Scanner scanner) {
            switch (type.toLowerCase()) {
                case "human":
                    return new Player(name, new HumanStrategy(scanner));
                case "computer_random":
                    return new Player(name + " (Random)", new RandomStrategy());
                case "computer_rock":
                    return new Player(name + " (RockOnly)", new AlwaysRockStrategy());
                case "computer_paper":
                    return new Player(name + " (PaperOnly)", new Strategy.AlwaysPaperStrategy());
                case "computer_scissors":
                    return new Player(name + " (ScissorsOnly)", new Strategy.AlwaysScissorsStrategy());
                case "computer_intelligent":
                    return new Player(name + " (Smart)", new Strategy.IntelligentStrategy());
                default:
                    throw new IllegalArgumentException("未知的玩家类型");
            }
        }
    }
}
