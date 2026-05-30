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
import java.util.Locale;

public class BlockDenseTest {
    private static final int COUNT_OF_TOPS = 200;
    private static final int BLOCK_SIZE = 10;
    private static final boolean WEIGHTED = true;
    private static final int MIN_WEIGHT = 1;
    private static final int MAX_WEIGHT = 10;

    public static void main(String[] args) {
        MyGraphClass graph = generateGoodBlockDenseGraph(
                COUNT_OF_TOPS,
                BLOCK_SIZE,
                WEIGHTED,
                MIN_WEIGHT,
                MAX_WEIGHT
        );
        System.out.println("блочно-плотный граф");
        System.out.println(graph);
        System.out.println("количество вершин: " + graph.getCountOfTops());
        System.out.println("количество рёбер: " + graph.getCountOfEdges());
        System.out.println("плотность: " + String.format(Locale.US, "%.6f", graph.getDensity()));
        System.out.println("взвешенный: " + graph.isWeighted());
        System.out.println();

        long startCompression = System.nanoTime();
        DAGCompressionClass compression = DAGCompressorClass.compressBlocks(graph, BLOCK_SIZE);
        long endCompression = System.nanoTime();

        System.out.println("DAG-сжатие");
        System.out.println(compression);
        System.out.println("|A| = " + compression.getClusterEdges().size());
        System.out.println("|E'| = " + compression.getCompressedEdges().size());
        System.out.println("размер DAG-сжатия |A| + |E'| = " + compression.getDAGCompressionSize());

        double compressionRatio = graph.getCountOfEdges() / (double) compression.getDAGCompressionSize();
        System.out.println("коэффициент уменьшения m / (|A| + |E'|) = " +
                String.format(Locale.US, "%.2f", compressionRatio));
        System.out.println("время DAG-сжатия: " + nanosToMillis(endCompression - startCompression) + " мс");
        System.out.println();

        System.out.println("проверка корректности DAG-сжатия");
        DAGCompressionCheckerClass.printCheckResult(graph, compression);

        long startSwitching = System.nanoTime();
        SwitchingGraphClass switchingGraph = SwitchingGraphBuilderClass.buildSwitchingGraph(compression);
        long endSwitching = System.nanoTime();

        System.out.println("switching graph");
        System.out.println(switchingGraph);
        System.out.println("|V''| = " + switchingGraph.getCountOfTops());
        System.out.println("|E''| = " + switchingGraph.getCountOfEdges());

        double switchingRatio = graph.getCountOfEdges() / (double) switchingGraph.getCountOfEdges();
        System.out.println("коэффициент уменьшения m / |E''| = " +
                String.format(Locale.US, "%.2f", switchingRatio));
        System.out.println("время построения switching graph: " + nanosToMillis(endSwitching - startSwitching) + " мс");
        System.out.println();

        int startTop = 0;

        long startDfs = System.nanoTime();
        List<Integer> dfsResult = BFSDFSForSwitchingGraphClass.DFS(switchingGraph, startTop);
        long endDfs = System.nanoTime();

        System.out.println("DFS");
        System.out.println("стартовая вершина: " + startTop);
        System.out.println("количество достижимых исходных вершин: " + dfsResult.size());
        System.out.println("время DFS: " + nanosToMillis(endDfs - startDfs) + " мс");
        System.out.println();

        if (!graph.isWeighted()) {
            long startBfs = System.nanoTime();
            List<Integer> bfsResult = BFSDFSForSwitchingGraphClass.BFS(switchingGraph, startTop);
            long endBfs = System.nanoTime();

            System.out.println("BFS");
            System.out.println("стартовая вершина: " + startTop);
            System.out.println("количество достижимых исходных вершин: " + bfsResult.size());
            System.out.println("время BFS: " + nanosToMillis(endBfs - startBfs) + " мс");
            System.out.println();
        } else {
            System.out.println("BFS");
            System.out.println("BFS не запускался, так как граф взвешенный");
            System.out.println();
        }

        long startDijkstra = System.nanoTime();
        int[] distances = DijkstraForSwitchingGraphClass.dijkstra(switchingGraph, startTop);
        long endDijkstra = System.nanoTime();

        System.out.println("Дейкстра");
        System.out.println("стартовая вершина: " + startTop);
        System.out.println("время Дейкстры: " + nanosToMillis(endDijkstra - startDijkstra) + " мс");
    }

    private static MyGraphClass generateGoodBlockDenseGraph(int countOfTops, int blockSize,
                                                            boolean weighted, int minWeight, int maxWeight) {
        MyGraphClass graph = new MyGraphClass(countOfTops, weighted, true);
        int countOfBlocks = countOfTops / blockSize;
        for (int startBlock = 0; startBlock < countOfBlocks; startBlock++) {
            for (int finishBlock = 0; finishBlock < countOfBlocks; finishBlock++) {
                if (startBlock == finishBlock) {
                    continue;
                }
                int weight = getBlockPairWeight(startBlock, finishBlock, weighted, minWeight, maxWeight);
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

    private static int getBlockPairWeight(int startBlock, int finishBlock,
                                          boolean weighted, int minWeight, int maxWeight) {
        if (!weighted) {
            return 1;
        }
        int range = maxWeight - minWeight + 1;
        return minWeight + Math.floorMod(startBlock * 31 + finishBlock * 17, range);
    }

    private static double nanosToMillis(long nanos) {
        return nanos / 1_000_000.0;
    }
}