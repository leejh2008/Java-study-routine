package GameOnline;

/**
 * ★新增：AI 提示算法
 *
 * 思路（很简单，不用背）：
 * 把棋盘上每个空点都试一遍，假想在那里落一颗子，给这个点打分。
 * 分数 = 我方在这个点的价值 × 2 + 对方在这个点的价值
 *   - 我方价值：我下这里能连几个子
 *   - 对方价值：对方要是下这里能连几个子，那我得提前堵
 * 最后挑分数最高的点，就是提示给玩家的位置。
 */
public class AiHint {

    /**
     * 找最佳落点
     *
     * @param board   15×15 棋盘，0空 1黑 2白
     * @param myColor 该谁走了，1黑 2白
     * @return int[]{x, y}，数组下标 0 是列，1 是行
     */
    public static int[] findBest(int[][] board, int myColor) {
        // 空棋盘直接下天元（正中间），这是五子棋常识
        boolean empty = true;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] != 0) {
                    empty = false;
                }
            }
        }
        if (empty) {
            return new int[]{7, 7};
        }

        int bestScore = -1;
        int bestX = -1;
        int bestY = -1;
        int oppColor;
        if (myColor == 1) {
            oppColor = 2;
        } else {
            oppColor = 1;
        }

        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board.length; x++) {
                if (board[y][x] != 0) {
                    continue;//有子的点跳过
                }
                if (!nearStone(board, x, y)) {
                    continue;//离已有棋子太远的点不用算，省时间
                }
                int myScore = evaluate(board, x, y, myColor);
                int oppScore = evaluate(board, x, y, oppColor);
                int score = myScore * 2 + oppScore;
                if (score > bestScore) {
                    bestScore = score;
                    bestX = x;
                    bestY = y;
                }
            }
        }

        // 兜底：极端情况（棋盘下满）返回中心
        if (bestX == -1) {
            bestX = 7;
            bestY = 7;
        }
        return new int[]{bestX, bestY};
    }

    // 判断 (x,y) 周围两格内有没有棋子
    private static boolean nearStone(int[][] board, int x, int y) {
        for (int dy = -2; dy <= 2; dy++) {
            for (int dx = -2; dx <= 2; dx++) {
                int nx = x + dx;
                int ny = y + dy;
                if (nx < 0 || nx >= board.length || ny < 0 || ny >= board.length) {
                    continue;
                }
                if (board[ny][nx] != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 打分：假想在 (x,y) 落一个 color 色的子，四个方向一共能形成多大的威胁
     */
    private static int evaluate(int[][] board, int x, int y, int color) {
        // 四个方向：横、竖、右下、右上
        int[] dx = {1, 0, 1, 1};
        int[] dy = {0, 1, 1, -1};
        int total = 0;

        for (int d = 0; d < 4; d++) {
            int cnt = 1;//算上自己要下的这颗
            int open = 0;//两头有几个空位（能继续延伸的方向数）

            // 正方向数同色棋子
            int i = x + dx[d];
            int j = y + dy[d];
            while (i >= 0 && i < board.length && j >= 0 && j < board.length && board[j][i] == color) {
                cnt++;
                i = i + dx[d];
                j = j + dy[d];
            }
            if (i >= 0 && i < board.length && j >= 0 && j < board.length && board[j][i] == 0) {
                open++;
            }

            // 反方向数同色棋子
            i = x - dx[d];
            j = y - dy[d];
            while (i >= 0 && i < board.length && j >= 0 && j < board.length && board[j][i] == color) {
                cnt++;
                i = i - dx[d];
                j = j - dy[d];
            }
            if (i >= 0 && i < board.length && j >= 0 && j < board.length && board[j][i] == 0) {
                open++;
            }

            total = total + patternScore(cnt, open);
        }
        return total;
    }

    // 连子数和两端空位 -> 分数
    private static int patternScore(int cnt, int open) {
        if (cnt >= 5) {
            return 1000000;//直接五连，最高分
        }
        if (cnt == 4) {
            if (open == 2) return 50000;//活四，对面挡不住
            if (open == 1) return 8000;//冲四
            return 0;
        }
        if (cnt == 3) {
            if (open == 2) return 5000;//活三
            if (open == 1) return 500;//眠三
            return 0;
        }
        if (cnt == 2) {
            if (open == 2) return 300;//活二
            if (open == 1) return 50;
            return 0;
        }
        if (cnt == 1) {
            if (open == 2) return 10;
            if (open == 1) return 2;
            return 0;
        }
        return 0;
    }
}
