package com.Project.Tasks.Task4;

import com.Project.Tasks.Task3.SwitchingGraphClass;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraForSwitchingGraphClass {
    private static class TopDistance {
        private int top;
        private int distance;

        public TopDistance(int top, int distance) {
            this.top = top;
            this.distance = distance;
        }

        public int getTop() {
            return top;
        }

        public int getDistance() {
            return distance;
        }
    }

    public static int[] dijkstra(SwitchingGraphClass switchingGraphClass, int startTop) {
        int[] distances = new int[switchingGraphClass.getCountOfTops()];
        Arrays.fill(distances, Integer.MAX_VALUE / 2);

        PriorityQueue<TopDistance> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(TopDistance::getDistance));
        distances[startTop] = 0;
        priorityQueue.add(new TopDistance(startTop, 0));

        while (!priorityQueue.isEmpty()) {
            TopDistance currentTopDistance = priorityQueue.poll();
            int currentTop = currentTopDistance.getTop();
            int currentDistance = currentTopDistance.getDistance();
            // если в очереди лежит устаревшая запись, пропускаю ее
            // потому что в PriorityQueue может лежать старая версия расстояния,
            // которая вообще не нужна больше и не актуальна
            if (currentDistance != distances[currentTop]) {
                continue;
            }
            for (Map.Entry<Integer, Integer> entry : switchingGraphClass.getNeighborTops(currentTop).entrySet()) {
                int nextTop = entry.getKey();
                int weight = entry.getValue();
                int newDistance = distances[currentTop] + weight;

                if (newDistance < distances[nextTop]) {
                    distances[nextTop] = newDistance;
                    priorityQueue.add(new TopDistance(nextTop, newDistance));
                }
            }
        }
        return distances;
    }

    public static void printDistancesToTopsFromOriginalGraph(SwitchingGraphClass switchingGraphClass, int[] distances) {
        System.out.println("Расстояния до исходных вершин: ");
        for (int top = 0; top < switchingGraphClass.getStartCountOfTops(); top++) {
            if (distances[top] == Integer.MAX_VALUE / 2) {
                System.out.println("до вершины " + top + " путей нет");
            } else {
                System.out.println("до вершины " + top + " кратчайшее расстояние " + distances[top]);
            }
        }
    }



}