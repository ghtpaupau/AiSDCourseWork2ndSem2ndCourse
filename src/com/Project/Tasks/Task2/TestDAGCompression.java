package com.Project.Tasks.Task2;

import com.Project.Tasks.Task1.Edge;
import com.Project.Tasks.Task1.MyGraphClass;

public class TestDAGCompression {
    public static void main(String[] args) {
        MyGraphClass myGraphClass = new MyGraphClass(
                6, // вершины
                false, // невзвешенный
                true // ориентированный
        );
        // {0, 1, 2} -> {3, 4, 5}
        for (int start = 0; start <= 2; start++) {
            for (int finish = 3; finish <= 5; finish++) {
                myGraphClass.addEdge(start, finish, 1);
            }
        }
        // отдельное ребро для теста, оно не входит в блок
        myGraphClass.addEdge(5, 0, 1);
        System.out.println("Исходный граф");
        System.out.println(myGraphClass);
        for (Edge edge : myGraphClass.getEdges()) {
            System.out.println(edge);
        }
        DAGCompressionClass compression = DAGCompressorClass.compressBlocks(myGraphClass, 3);
        System.out.println();
        System.out.println("DAG-сжатие");
        System.out.println(compression);
        System.out.println();
        System.out.println("clusterEdges (A):");
        for (Edge edge : compression.getClusterEdges()) {
            System.out.println(edge);
        }

        System.out.println();
        System.out.println("compressedEdges (E'):");
        for (Edge edge : compression.getCompressedEdges()) {
            System.out.println(edge);
        }

        System.out.println();
        System.out.println();
        DAGCompressionCheckerClass.printCheckResult(myGraphClass, compression);
    }




}