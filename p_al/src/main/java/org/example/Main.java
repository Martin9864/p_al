package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;

public class Main {
    static final int INF = 1_000_000_000;

    public static void main(String[] args) {
        char[] v = {'A', 'B', 'C', 'D', 'E', 'F'};

        int[][] g = {
                //A    B    C    D    E    F
                {  0,   7,   9, INF, INF,  14}, // A
                {  7,   0,  10,  15, INF, INF}, // B
                {  9,  10,   0,  11, INF,   2}, // C
                {INF,  15,  11,   0,   6, INF}, // D
                {INF, INF, INF,   6,   0,   9}, // E
                { 14, INF,   2, INF,   9,   0}  // F
        };

        int start = 0; // A
        Result res = dijkstraWithSteps(g, start, v);

        System.out.println("\nИтог:");
        for (int i = 0; i < v.length; i++) {
            System.out.printf("%c: dist=%s, path=%s%n",
                    v[i],
                    res.dist[i] >= INF ? "∞" : String.valueOf(res.dist[i]),
                    buildPath(res.parent, start, i, v)
            );
        }
    }

    static class Result {
        int[] dist;
        int[] parent;
        Result(int[] dist, int[] parent) {
            this.dist = dist;
            this.parent = parent;
        }
    }

    static Result dijkstraWithSteps(int[][] g, int s, char[] vNames) {
        int n = g.length;
        int[] dist = new int[n];
        int[] parent = new int[n];
        boolean[] used = new boolean[n];

        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);
        dist[s] = 0;

        System.out.println("Старт: " + vNames[s]);
        printRow(0, '-', dist, parent, used, vNames);

        for (int iter = 1; iter <= n; iter++) {
            int u = -1;
            int best = INF;

            for (int i = 0; i < n; i++) {
                if (!used[i] && dist[i] < best) {
                    best = dist[i];
                    u = i;
                }
            }

            if (u == -1) break;

            used[u] = true;


            for (int to = 0; to < n; to++) {
                if (!used[to] && g[u][to] < INF) {
                    int nd = dist[u] + g[u][to];
                    if (nd < dist[to]) {
                        dist[to] = nd;
                        parent[to] = u;
                    }
                }
            }

            printRow(iter, vNames[u], dist, parent, used, vNames);
        }

        return new Result(dist, parent);
    }

    static void printRow(int step, char picked, int[] dist, int[] parent, boolean[] used, char[] v) {
        System.out.printf("Шаг %d, выбрали: %c | used: ", step, picked);
        for (int i = 0; i < v.length; i++) {
            if (used[i]) System.out.print(v[i] + " ");
        }
        System.out.print("\n  dist:   ");
        for (int i = 0; i < v.length; i++) {
            String d = dist[i] >= INF ? "∞" : String.valueOf(dist[i]);
            System.out.printf("%c=%-3s ", v[i], d);
        }
        System.out.print("\n  parent: ");
        for (int i = 0; i < v.length; i++) {
            char p = parent[i] == -1 ? '-' : v[parent[i]];
            System.out.printf("%c=%c   ", v[i], p);
        }
        System.out.println("\n");
    }

    static String buildPath(int[] parent, int start, int to, char[] v) {
        if (to == start) return String.valueOf(v[start]);
        if (parent[to] == -1) return "нет пути";

        int[] tmp = new int[v.length];
        int k = 0;
        int cur = to;
        while (cur != -1) {
            tmp[k++] = cur;
            if (cur == start) break;
            cur = parent[cur];
        }
        if (tmp[k - 1] != start) return "нет пути";

        StringBuilder sb = new StringBuilder();
        for (int i = k - 1; i >= 0; i--) {
            sb.append(v[tmp[i]]);
            if (i != 0) sb.append("->");
        }
        return sb.toString();
    }
}
