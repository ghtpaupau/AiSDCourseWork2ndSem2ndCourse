package com.Project.Tasks.Task2;

import com.Project.Tasks.Task1.Edge;
import com.Project.Tasks.Task1.MyGraphClass;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DAGCompressionCheckerClass {
    public static void printCheckResult(MyGraphClass graph, DAGCompressionClass compression) {
        Map<EdgeKey, Integer> originalEdges = buildOriginalEdgesMap(graph);
        Map<EdgeKey, Integer> decompressedEdges = buildDecompressedEdgesMap(compression);
        System.out.println("проверка DAG-сжатия");
        System.out.println("ребер в исходном графе: " + originalEdges.size());
        System.out.println("ребер после разжатия: " + decompressedEdges.size());
        boolean hasErrors = false;
        for (Map.Entry<EdgeKey, Integer> entry : originalEdges.entrySet()) {
            EdgeKey edgeKey = entry.getKey();
            int originalWeight = entry.getValue();
            if (!decompressedEdges.containsKey(edgeKey)) {
                System.out.println("ошибка: ребро есть в исходном графе, но отсутствует после разжатия: " + edgeKey);
                hasErrors = true;
                continue;
            }
            int decompressedWeight = decompressedEdges.get(edgeKey);
            if (originalWeight != decompressedWeight) {
                System.out.println(
                        "ошибка веса у ребра " + edgeKey +
                                ": исходный вес = " + originalWeight +
                                ", после разжатия = " + decompressedWeight
                );
                hasErrors = true;
            }
        }
        for (EdgeKey edgeKey : decompressedEdges.keySet()) {
            if (!originalEdges.containsKey(edgeKey)) {
                System.out.println("ошибка: после разжатия появилось лишнее ребро: " + edgeKey);
                hasErrors = true;
            }
        }
        if (!hasErrors) {
            System.out.println("DAG-сжатие корректно: после разжатия получился исходный граф");
        } else {
            System.out.println("DAG-сжатие некорректно");
        }
        System.out.println();
    }

    private static Map<EdgeKey, Integer> buildOriginalEdgesMap(MyGraphClass myGraphClass) {
        Map<EdgeKey, Integer> originalEdges = new LinkedHashMap<>();
        for (int start = 0; start < myGraphClass.getCountOfTops(); start++) {
            for (Map.Entry<Integer, Integer> entry : myGraphClass.getNeighboringTops(start).entrySet()) {
                int finish = entry.getKey();
                int weight = entry.getValue();
                originalEdges.put(new EdgeKey(start, finish), weight);
            }
        }
        return originalEdges;
    }

    private static Map<EdgeKey, Integer> buildDecompressedEdgesMap(DAGCompressionClass compression) {
        Map<EdgeKey, Integer> decompressedEdges = new LinkedHashMap<>();
        for (Edge compressedEdge : compression.getCompressedEdges()) {
            int compressionStart = compressedEdge.getStart();
            int compressionFinish = compressedEdge.getFinish();
            int weight = compressedEdge.getWeight();
            List<Integer> startCluster = compression.getCluster(compressionStart);
            List<Integer> finishCluster = compression.getCluster(compressionFinish);
            for (int start : startCluster) {
                for (int finish : finishCluster) {
                    EdgeKey edgeKey = new EdgeKey(start, finish);
                    if (!decompressedEdges.containsKey(edgeKey)) {
                        decompressedEdges.put(edgeKey, weight);
                    } else {
                        int oldWeight = decompressedEdges.get(edgeKey);

                        if (weight < oldWeight) {
                            decompressedEdges.put(edgeKey, weight);
                        }
                    }
                }
            }
        }
        return decompressedEdges;
    }





}