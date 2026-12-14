package lanqiao;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Scanner;

/**
 * @author jinhong
 * @date 2026/12/5 13:48
 * @description 路径之谜 栈 剪枝
 */
public class Main12051 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n == 0) return;
        int[] north = new int[n];
        int[] west = new int[n];
        for (int i = 0; i < n; i++) {
            north[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            west[i] = sc.nextInt();
        }
        boolean[][] via = new boolean[n][n];
        int[] dx = {-1, 1, 0, 0};//上下左右
        int[] dy = {0, 0, -1, 1};

        Deque<int[]> stack = new ArrayDeque<>();//双端队列当栈
        stack.push(new int[]{0, 0, 0});
        via[0][0] = true;//布尔标记已经走过
        north[0]--;
        west[0]--;
        boolean found = false;
        while (!stack.isEmpty()) {
            int[] top = stack.peek();
            int x = top[0];
            int y = top[1];
            if (x == n - 1 && y == n - 1) {//当前位置是东南角（终点）
                boolean ok = true;
                for (int i = 0; i < n; i++) {
                    if (north[i] != 0 || west[i] != 0) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    found = true;
                    break;
                }
                stack.pop();
                via[x][y] = false;
                north[y]++;
                west[x]++;
                continue;
            }
            if (top[2] < 4) {
                int d = top[2]++;
                int nx = x + dx[d];
                int ny = y + dy[d];
                if (nx < 0 || ny < 0 || nx >= n || ny >= n) continue;
                if (via[nx][ny]) continue;
                if (north[ny] <= 0 || west[nx] <= 0) continue;
                stack.push(new int[]{nx, ny, 0});
                via[nx][ny] = true;
                north[ny]--;
                west[nx]--;
            } else {
                stack.pop();
                via[x][y] = false;
                north[y]++;
                west[x]++;
            }
        }
        if (found) {
            StringBuilder sb = new StringBuilder();
            Iterator<int[]> it = stack.descendingIterator();
            while (it.hasNext()) {
                int[] pos = it.next();
                if (sb.length() > 0) sb.append(" ");
                sb.append(pos[0] * n + pos[1]);
            }
            System.out.println(sb);
        }


    }
}
