package com.Project.Tasks.Task1;

public class Main {
    public static void main(String[] args) {
        MyGraphClass sparseGraph = GraphGeneratorClass.generateRareGraph(
                10, // кол-во вершин
                2, // примерно 2 ребра на вершину
                false, // невзвешенный
                true, // ориентированный
                1, // min вес
                1, // max вес
                50 // коэфф рандома
        );

        MyGraphClass denseGraph = GraphGeneratorClass.generateDenseGraph(
                10, // кол-во вершин
                0.5, // плотность
                false, // невзвешенный
                true, // ориентированный
                1, // min вес
                1, // max вес
                50
        );

        MyGraphClass weightedDenseGraph = GraphGeneratorClass.generateDenseGraph(
                10, // кол-во вершин
                0.5, // плотность
                true, // взвешенный
                true, // ориентированный
                1, // min вес
                10, // max вес
                50
        );

        printGraph("разреженный граф", sparseGraph);
        printGraph("плотный граф", denseGraph);
        printGraph("взвешенный плотный граф", weightedDenseGraph);
    }

    private static void printGraph(String name, MyGraphClass graph) {
        System.out.println(name);
        System.out.println(graph);
        for (Edge edge : graph.getEdges()) {
            System.out.println(edge);
        }
        System.out.println();
    }





}