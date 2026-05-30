package com.Project.Tasks.Task5;

import com.Project.Tasks.Task1.GraphGeneratorClass;
import com.Project.Tasks.Task1.MyGraphClass;
import com.Project.Tasks.Task2.DAGCompressionClass;
import com.Project.Tasks.Task2.DAGCompressorClass;
import com.Project.Tasks.Task3.BFSDFSForSwitchingGraphClass;
import com.Project.Tasks.Task3.SwitchingGraphBuilderClass;
import com.Project.Tasks.Task3.SwitchingGraphClass;
import com.Project.Tasks.Task4.DijkstraForSwitchingGraphClass;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class Tests {
    private static final int BLOCK_SIZE = 10;
    private static final boolean ORIENTED = true;
    private static final int UNWEIGHTED_MIN_WEIGHT = 1;
    private static final int UNWEIGHTED_MAX_WEIGHT = 1;
    private static final int WEIGHTED_MIN_WEIGHT = 1;
    private static final int WEIGHTED_MAX_WEIGHT = 10;
    private static final long generateParameter = 50;

    public static void main(String[] args) {
        warmUp();
        List<TestingResultClass> results = new ArrayList<>();
        int[] rareSizes = {100, 300, 500, 1000};
        int[] denseSizes = {100, 200, 300, 500};
        int edgesForTop = 3;
        double denseDensity = 0.6;
        // разреженные невзвешенные графы
        for (int n : rareSizes) {
            results.add(runTest(
                    "rareUnweighted",
                    () -> GraphGeneratorClass.generateRareGraph(
                            n,
                            edgesForTop,
                            false,
                            ORIENTED,
                            UNWEIGHTED_MIN_WEIGHT,
                            UNWEIGHTED_MAX_WEIGHT,
                            generateParameter
                    )
            ));
        }
        // плотные невзвешенные графы
        for (int n : denseSizes) {
            results.add(runTest(
                    "denseUnweighted",
                    () -> GraphGeneratorClass.generateDenseGraph(
                            n,
                            denseDensity,
                            false,
                            ORIENTED,
                            UNWEIGHTED_MIN_WEIGHT,
                            UNWEIGHTED_MAX_WEIGHT,
                            generateParameter
                    )
            ));
        }
        // разреженные взвешенные графы
        for (int n : rareSizes) {
            results.add(runTest(
                    "rareWeighted",
                    () -> GraphGeneratorClass.generateRareGraph(
                            n,
                            edgesForTop,
                            true,
                            ORIENTED,
                            WEIGHTED_MIN_WEIGHT,
                            WEIGHTED_MAX_WEIGHT,
                            generateParameter
                    )
            ));
        }
        // плотные взвешенные графы
        for (int n : denseSizes) {
            results.add(runTest(
                    "denseWeighted",
                    () -> GraphGeneratorClass.generateDenseGraph(
                            n,
                            denseDensity,
                            true,
                            ORIENTED,
                            WEIGHTED_MIN_WEIGHT,
                            WEIGHTED_MAX_WEIGHT,
                            generateParameter
                    )
            ));
        }
        System.out.println();
        System.out.println(TestingResultClass.helpingMethod());
        for (TestingResultClass result : results) {
            System.out.println(result.printInfo());
        }
        System.out.println();
        System.out.println("-1: BFS не запускался, так как граф взвешенный");
    }

    private static TestingResultClass runTest(String graphType, Supplier<MyGraphClass> graphSupplier) {
        runGarbageCollector();
        long memoryBefore = getUsedMemoryBytes();

        long startGeneration = System.nanoTime();
        MyGraphClass graph = graphSupplier.get();
        long endGeneration = System.nanoTime();

        int startTop = 0;

        long startCompression = System.nanoTime();
        DAGCompressionClass compression = DAGCompressorClass.compressBlocks(graph, BLOCK_SIZE);
        long endCompression = System.nanoTime();

        long startSwitching = System.nanoTime();
        SwitchingGraphClass switchingGraph = SwitchingGraphBuilderClass.buildSwitchingGraph(compression);
        long endSwitching = System.nanoTime();

        long startDfs = System.nanoTime();
        BFSDFSForSwitchingGraphClass.DFS(switchingGraph, startTop);
        long endDfs = System.nanoTime();

        double bfsTimeMs;

        if (!graph.isWeighted()) {
            long startBfs = System.nanoTime();
            BFSDFSForSwitchingGraphClass.BFS(switchingGraph, startTop);
            long endBfs = System.nanoTime();

            bfsTimeMs = nanoSecondsToMilliSeconds(endBfs - startBfs);
        } else {
            bfsTimeMs = -1.0;
        }

        long startDijkstra = System.nanoTime();
        DijkstraForSwitchingGraphClass.dijkstra(switchingGraph, startTop);
        long endDijkstra = System.nanoTime();

        long memoryAfter = getUsedMemoryBytes();

        double memoryMb = Math.max(0.0, bytesToMb(memoryAfter - memoryBefore));

        return new TestingResultClass(
                graphType,
                graph.getCountOfTops(),
                graph.getCountOfEdges(),
                graph.getDensity(),
                compression.getCountOfCompressionTops(),
                compression.getClusterEdges().size(),
                compression.getCompressedEdges().size(),
                compression.getDAGCompressionSize(),
                switchingGraph.getCountOfTops(),
                switchingGraph.getCountOfEdges(),
                nanoSecondsToMilliSeconds(endGeneration - startGeneration),
                nanoSecondsToMilliSeconds(endCompression - startCompression),
                nanoSecondsToMilliSeconds(endSwitching - startSwitching),
                nanoSecondsToMilliSeconds(endDfs - startDfs),
                bfsTimeMs,
                nanoSecondsToMilliSeconds(endDijkstra - startDijkstra),
                memoryMb
        );
    }

    private static void warmUp() {
        MyGraphClass unweightedGraph = GraphGeneratorClass.generateRareGraph(
                50,
                2,
                false,
                true,
                1,
                1,
                1
        );

        DAGCompressionClass unweightedCompression = DAGCompressorClass.compressBlocks(unweightedGraph, 10);
        SwitchingGraphClass unweightedSwitchingGraph =
                SwitchingGraphBuilderClass.buildSwitchingGraph(unweightedCompression);
        BFSDFSForSwitchingGraphClass.DFS(unweightedSwitchingGraph, 0);
        BFSDFSForSwitchingGraphClass.BFS(unweightedSwitchingGraph, 0);
        DijkstraForSwitchingGraphClass.dijkstra(unweightedSwitchingGraph, 0);
        MyGraphClass weightedGraph = GraphGeneratorClass.generateRareGraph(
                50,
                2,
                true,
                true,
                1,
                10,
                2
        );

        DAGCompressionClass weightedCompression = DAGCompressorClass.compressBlocks(weightedGraph, 10);
        SwitchingGraphClass weightedSwitchingGraph =
                SwitchingGraphBuilderClass.buildSwitchingGraph(weightedCompression);
        BFSDFSForSwitchingGraphClass.DFS(weightedSwitchingGraph, 0);
        DijkstraForSwitchingGraphClass.dijkstra(weightedSwitchingGraph, 0);
    }

    private static double nanoSecondsToMilliSeconds(long nanoSeconds) {
        return nanoSeconds / 1_000_000.0;
    }

    private static long getUsedMemoryBytes() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory(); // выделенная - свободная
    }

    private static double bytesToMb(long bytes) {
        return bytes / 1024.0 / 1024.0;
    }

    // метод для очистки памяти
    private static void runGarbageCollector() {
        System.gc();

        try {
            Thread.sleep(50);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}