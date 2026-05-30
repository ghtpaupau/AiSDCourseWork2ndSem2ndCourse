package com.Project.Tasks.Task5;

import com.Project.Tasks.Task1.MyGraphClass;
import com.Project.Tasks.Task2.DAGCompressionCheckerClass;
import com.Project.Tasks.Task2.DAGCompressionClass;
import com.Project.Tasks.Task2.DAGCompressorClass;
import com.Project.Tasks.Task3.BFSDFSForSwitchingGraphClass;
import com.Project.Tasks.Task3.SwitchingGraphBuilderClass;
import com.Project.Tasks.Task3.SwitchingGraphClass;
import com.Project.Tasks.Task4.DijkstraForSwitchingGraphClass;

import java.util.List;

public class UndirectedGraphTest {
    private static final int COUNT_OF_TOPS = 12;
    private static final int BLOCK_SIZE = 3;

    public static void main(String[] args) {
        testUndirectedUnweightedGraph();
        System.out.println();
        System.out.println("==================================================");
        System.out.println();
        testUndirectedWeightedGraph();
    }

    private static void testUndirectedUnweightedGraph() {
        System.out.println("неориентированный невзвешенный граф");
        MyGraphClass graph = generateUndirectedBlockDenseGraph(COUNT_OF_TOPS, BLOCK_SIZE, false);
        System.out.println("исходный граф:");
        System.out.println(graph);
        DAGCompressionClass compression = DAGCompressorClass.compressBlocks(graph, BLOCK_SIZE);
        System.out.println();
        System.out.println("DAG-сжатие:");
        System.out.println(compression);
        System.out.println();
        System.out.println("проверка DAG-сжатия:");
        DAGCompressionCheckerClass.printCheckResult(graph, compression);
        SwitchingGraphClass switchingGraph = SwitchingGraphBuilderClass.buildSwitchingGraph(compression);
        System.out.println("Switching graph:");
        System.out.println(switchingGraph);
        int startTop = 0;
        System.out.println();
        List<Integer> dfsResult = BFSDFSForSwitchingGraphClass.DFS(switchingGraph, startTop);
        System.out.println("DFS от вершины " + startTop + ":");
        System.out.println(dfsResult);
        System.out.println();
        List<Integer> bfsResult = BFSDFSForSwitchingGraphClass.BFS(switchingGraph, startTop);
        System.out.println("BFS от вершины " + startTop + ":");
        System.out.println(bfsResult);
        System.out.println();
        int[] distances = DijkstraForSwitchingGraphClass.dijkstra(switchingGraph, startTop);
        System.out.println("Дейкстра от вершины " + startTop + ":");
        printDistancesToOriginalTops(distances, graph.getCountOfTops());
    }

    private static void testUndirectedWeightedGraph() {
        System.out.println("неориентированный взвешенный граф");
        MyGraphClass graph = generateUndirectedBlockDenseGraph(COUNT_OF_TOPS, BLOCK_SIZE, true);
        System.out.println("исходный граф:");
        System.out.println(graph);
        DAGCompressionClass compression = DAGCompressorClass.compressBlocks(graph, BLOCK_SIZE);
        System.out.println();
        System.out.println("DAG-сжатие:");
        System.out.println(compression);
        System.out.println();
        System.out.println("проверка DAG-сжатия:");
        DAGCompressionCheckerClass.printCheckResult(graph, compression);
        SwitchingGraphClass switchingGraph = SwitchingGraphBuilderClass.buildSwitchingGraph(compression);
        System.out.println("Switching graph:");
        System.out.println(switchingGraph);
        int startTop = 0;
        System.out.println();
        List<Integer> dfsResult = BFSDFSForSwitchingGraphClass.DFS(switchingGraph, startTop);
        System.out.println("DFS от вершины " + startTop + ":");
        System.out.println(dfsResult);
        System.out.println();
        int[] distances = DijkstraForSwitchingGraphClass.dijkstra(switchingGraph, startTop);
        System.out.println("Дейкстра от вершины " + startTop + ":");
        printDistancesToOriginalTops(distances, graph.getCountOfTops());
    }

    private static MyGraphClass generateUndirectedBlockDenseGraph(int countOfTops, int blockSize, boolean weighted) {
        MyGraphClass graph = new MyGraphClass(countOfTops, weighted, false);
        int countOfBlocks = countOfTops / blockSize;
        for (int startBlock = 0; startBlock < countOfBlocks; startBlock++) {
            for (int finishBlock = startBlock + 1; finishBlock < countOfBlocks; finishBlock++) {
                int weight = getWeightForBlockPair(startBlock, finishBlock, weighted);
                int startFrom = startBlock * blockSize;
                int startTo = startFrom + blockSize;
                int finishFrom = finishBlock * blockSize;
                int finishTo = finishFrom + blockSize;
                for (int start = startFrom; start < startTo; start++) {
                    for (int finish = finishFrom; finish < finishTo; finish++) {
                        graph.addEdge(start, finish, weight);
                    }
                }
            }
        }
        return graph;
    }

    private static int getWeightForBlockPair(int startBlock, int finishBlock, boolean weighted) {
        if (!weighted) {
            return 1;
        }
        return 1 + Math.floorMod(startBlock * 31 + finishBlock * 17, 9);
    }

    private static void printDistancesToOriginalTops(int[] distances, int originalCountOfTops) {
        for (int top = 0; top < originalCountOfTops; top++) {
            if (distances[top] >= Integer.MAX_VALUE / 8) {
                System.out.println("до вершины " + top + " пути нет");
            } else {
                System.out.println("до вершины " + top + " расстояние = " + distances[top]);
            }
        }
    }


}