package org;

public class State {
    // 胜负结果枚举
    enum Result {
        WIN, LOSE, DRAW
    }

    // [模式: State] 手势状态接口
    // 利用双分派技术消除 if-else
    interface HandState {
        Result compete(HandState other);

        // 具体处理方法
        Result competeWithRock();
        Result competeWithPaper();
        Result competeWithScissors();
        
        String getName();
    }

    // [模式: Flyweight] 手势枚举，实现享元模式
    enum HandGesture implements HandState {
        ROCK("石头") {
            @Override
            public Result compete(HandState other) {
                return other.competeWithRock();
            }

            @Override
            public Result competeWithRock() { return Result.DRAW; }

            @Override
            public Result competeWithPaper() { return Result.LOSE; }

            @Override
            public Result competeWithScissors() { return Result.WIN; }
        },
        PAPER("布") {
            @Override
            public Result compete(HandState other) {
                return other.competeWithPaper();
            }

            @Override
            public Result competeWithRock() { return Result.WIN; }

            @Override
            public Result competeWithPaper() { return Result.DRAW; }

            @Override
            public Result competeWithScissors() { return Result.LOSE; }
        },
        SCISSORS("剪刀") {
            @Override
            public Result compete(HandState other) {
                return other.competeWithScissors();
            }

            @Override
            public Result competeWithRock() { return Result.LOSE; }

            @Override
            public Result competeWithPaper() { return Result.WIN; }

            @Override
            public Result competeWithScissors() { return Result.DRAW; }
        };

        private final String name;

        HandGesture(String name) {
            this.name = name;
        }

        @Override
        public String getName() {
            return name;
        }
    }

    // [模式: Flyweight] 手势享元工厂
    static class HandStateFactory {
        public static HandState getHandState(String type) {
            switch (type.toLowerCase()) {
                case "rock":
                    return HandGesture.ROCK;
                case "paper":
                    return HandGesture.PAPER;
                case "scissors":
                    return HandGesture.SCISSORS;
                default:
                    throw new IllegalArgumentException("未知的手势类型: " + type);
            }
        }
    }
}
