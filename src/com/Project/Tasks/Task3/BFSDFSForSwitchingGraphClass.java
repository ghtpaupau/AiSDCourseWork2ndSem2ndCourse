package com.Project.Tasks.Task3;

import java.util.*;

public class BFSDFSForSwitchingGraphClass {
    // по стартовой исходной вершине startTop нахожу все исходные вершины,
    // до которых можно добраться через switching switchingGraphClass,
    // возвращаю их в порядке увеличения расстояния
    public static List<Integer> BFS(SwitchingGraphClass switchingGraphClass, int startTop) {
        int[] distances = new int[switchingGraphClass.getCountOfTops()];
        Arrays.fill(distances, Integer.MAX_VALUE / 2);
        Deque<Integer> deque = new ArrayDeque<>();
        distances[startTop] = 0;
        deque.addFirst(startTop);

        while (!deque.isEmpty()) {
            int current = deque.pollFirst();
            for (Map.Entry<Integer, Integer> entry : switchingGraphClass.getNeighborTops(current).entrySet()) {
                int next = entry.getKey();
                int weight = entry.getValue();
                if (distances[current] + weight < distances[next]) {
                    distances[next] = distances[current] + weight;
                    if (weight == 0) { // если вес 0, то кидаю в начало очереди, иначе в конец
                        deque.addFirst(next);
                    } else {
                        deque.addLast(next);
                    }
                }
            }
        }
        List<Integer> result = new ArrayList<>();
        for (int top = 0; top < switchingGraphClass.getStartCountOfTops(); ++top) {
            if (distances[top] != Integer.MAX_VALUE / 2) {
                result.add(top);
            }
        }
        result.sort(Comparator.comparingInt(top -> distances[top]));
        return result;
    }

    public static List<Integer> DFS(SwitchingGraphClass switchingGraphClass, int startTop) {
        boolean[] visited = new boolean[switchingGraphClass.getCountOfTops()];
        List<Integer> orderOfOriginalTops = new ArrayList<>(); // лист для хранения порядка расположения ориг вершин
        Deque<Integer> deque = new ArrayDeque<>();
        deque.push(startTop);
        while (!deque.isEmpty()) {
            int currentTop = deque.pop();
            if (visited[currentTop]) {
                continue;
            }
            visited[currentTop] = true;
            if (switchingGraphClass.isStartTop(currentTop)) { // если посещенная из исходного, то добавляем в обход
                orderOfOriginalTops.add(currentTop);
            }
            for (Integer nextTop : switchingGraphClass.getNeighborTops(currentTop).keySet()) {
                if (!visited[nextTop]) { // если посетил, то не кидаю
                    deque.push(nextTop); // кидаю наверх новые (то есть стек)
                }
            }
        }
        return orderOfOriginalTops;
    }




}