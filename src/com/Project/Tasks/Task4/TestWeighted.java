package com.Project.Tasks.Task4;

import com.Project.Tasks.Task1.Edge;
import com.Project.Tasks.Task1.MyGraphClass;
import com.Project.Tasks.Task2.DAGCompressionCheckerClass;
import com.Project.Tasks.Task2.DAGCompressionClass;
import com.Project.Tasks.Task2.DAGCompressorClass;
import com.Project.Tasks.Task3.BFSDFSForSwitchingGraphClass;
import com.Project.Tasks.Task3.SwitchingGraphBuilderClass;
import com.Project.Tasks.Task3.SwitchingGraphClass;

import java.util.List;

public class TestWeighted {
    public static void main(String[] args) {
        MyGraphClass graph = new MyGraphClass(
                6, // исходные вершины: 0..5
                true, // взвешенный граф
                true // ориентированный граф
        );
        // {0, 1, 2} -> {3, 4, 5}, вес у всех 7, чтобы можно было сжать два блока в один
        for (int start = 0; start <= 2; start++) {
            for (int finish = 3; finish <= 5; finish++) {
                graph.addEdge(start, finish, 7);
            }
        }
        graph.addEdge(5, 0, 4);

        System.out.println("исходный взвешенный граф");
        System.out.println(graph);
        for (Edge edge : graph.getEdges()) {
            System.out.println(edge);
        }

        DAGCompressionClass dagCompression = DAGCompressorClass.compressBlocks(graph, 3);
        System.out.println();
        System.out.println("DAG-сжатие");
        System.out.println(dagCompression);
        System.out.println();
        System.out.println("clusterEdges (A):");
        for (Edge edge : dagCompression.getClusterEdges()) {
            System.out.println(edge);
        }
        System.out.println();
        System.out.println("compressedEdges (E'):");
        for (Edge edge : dagCompression.getCompressedEdges()) {
            System.out.println(edge);
        }
        System.out.println();
        DAGCompressionCheckerClass.printCheckResult(graph, dagCompression);
        SwitchingGraphClass switchingGraph = SwitchingGraphBuilderClass.buildSwitchingGraph(dagCompression);
        System.out.println("Switching graph");
        System.out.println(switchingGraph);
        System.out.println();
        System.out.println("ребра switching graph:");
        for (Edge edge : switchingGraph.getEdges()) {
            System.out.println(edge);
        }

        int startTop = 1;

        System.out.println();
        List<Integer> dfsResult = BFSDFSForSwitchingGraphClass.DFS(switchingGraph, startTop);
        System.out.println("DFS от исходной вершины " + startTop + ":");
        System.out.println(dfsResult);
        System.out.println();
        int[] dijkstraDistances = DijkstraForSwitchingGraphClass.dijkstra(switchingGraph, startTop);
        System.out.println("Дейкстра от исходной вершины " + startTop + ":");
        DijkstraForSwitchingGraphClass.printDistancesToTopsFromOriginalGraph(switchingGraph, dijkstraDistances);
    }



}