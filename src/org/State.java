package org;

public class State {
    // 胜负结果枚举
    enum Result {
        WIN, LOSE, DRAW
    }

    // [模式4: State] 手势状态接口
    // 利用双分派技术消除 if-else
    interface HandState {
        Result compete(HandState other);

        // 具体处理方法
        Result competeWithRock();
        Result competeWithPaper();
        Result competeWithScissors();
        
        String getName();
    }

    // 具体状态：石头
    static class Rock implements HandState {
        @Override
        public String getName() { return "石头"; }

        @Override
        public Result compete(HandState other) {
            // 第一步分派：我是石头，请你(other)告诉我，面对石头你会怎么样
            return other.competeWithRock(); 
        }

        @Override
        public Result competeWithRock() { return Result.DRAW; }

        @Override
        public Result competeWithPaper() { return Result.LOSE; }  // 对方是布，我是石头 -> 我方输

        @Override
        public Result competeWithScissors() { return Result.WIN; } // 对方是剪刀，我是石头 -> 我方赢
    }

    // 具体状态：布
    static class Paper implements HandState {
        @Override
        public String getName() { return "布"; }
        @Override
        public Result compete(HandState other) { return other.competeWithPaper(); }

        @Override
        public Result competeWithRock() { return Result.WIN; } // 对方是石头，我是布 -> 我方赢
        
        @Override
        public Result competeWithPaper() { return Result.DRAW; } 
        
        @Override
        public Result competeWithScissors() { return Result.LOSE; } // 对方是剪刀，我是布 -> 我方输
    }

    // 具体状态：剪刀
    static class Scissors implements HandState {
        @Override
        public String getName() { return "剪刀"; }
        @Override
        public Result compete(HandState other) { return other.competeWithScissors(); }

        @Override
        public Result competeWithRock() { return Result.LOSE; } // 对方是石头，我是剪刀 -> 我方输
        
        @Override
        public Result competeWithPaper() { return Result.WIN; } // 对方是布，我是剪刀 -> 我方赢
        
        @Override
        public Result competeWithScissors() { return Result.DRAW; }
    }
}
