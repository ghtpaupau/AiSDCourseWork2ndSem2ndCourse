package com.Project.Tasks.Task1;

import java.util.*;

public class MyGraphClass {
    private int countOfTops; // вершины
    private int countOfEdges; // ребра
    private boolean weighted; // взвешенный
    private boolean oriented; // ориентированный
    private List<Map<Integer, Integer>> myGraphInList; // список смежности (так храню граф)


    public MyGraphClass(int countOfTops, boolean weighted, boolean oriented) {
        this.countOfTops = countOfTops;
        this.weighted = weighted;
        this.oriented = oriented;
        this.countOfEdges = 0;
        this.myGraphInList = new ArrayList<>();

        for (int i = 0; i < countOfTops; ++i) {
            myGraphInList.add(new LinkedHashMap<>());
        }
    }

    public boolean hasEdge(int start, int finish) {
        return myGraphInList.get(start).containsKey(finish);
    }

    public boolean addEdge(int start, int finish, int weight) {
        if (start == finish) { // без петель делаю
            return false;
        }

        if (!weighted) { // вес 1 у невзвешенного по дефолту
            weight = 1;
        }
        if (hasEdge(start, finish)) { // ребро есть
            return false;
        }
        myGraphInList.get(start).put(finish, weight);
        countOfEdges++;
        if (!oriented) { // сразу же кидаю обратное ребро для неориентированного
            myGraphInList.get(finish).put(start, weight);
        }
        return true;
    }

    public List<Edge> getEdges() {
        List<Edge> edges = new ArrayList<>();
        for (int start = 0; start < countOfTops; start++) {
            for (Map.Entry<Integer, Integer> entry : myGraphInList.get(start).entrySet()) {
                int finish = entry.getKey();
                int weight = entry.getValue();
                if (oriented) { // для ориентированного
                    edges.add(new Edge(start, finish, weight));
                } else { // для неориентированного дважды не дублируется
                    if (start < finish) {
                        edges.add(new Edge(start, finish, weight));
                    }
                }
            }
        }
        return edges;
    }

    public Integer  getWeight(int start, int finish) {
        return myGraphInList.get(start).get(finish);
    }

    public Map<Integer, Integer> getNeighboringTops(int top) {
        // коллекция с не модифицированной мапой для того, чтобы потом случайно не поменять ее содержимое
        return Collections.unmodifiableMap(myGraphInList.get(top));
    }

    public int getCountOfTops() {
        return countOfTops;
    }

    public int getCountOfEdges() {
        return countOfEdges;
    }

    public boolean isOriented() {
        return oriented;
    }

    public boolean isWeighted() {
        return weighted;
    }

    public int getMaxCountOfEdgesInPresentGraph() {
        if (oriented) {
            return countOfTops * (countOfTops - 1);
        }
        return countOfTops * (countOfTops - 1) / 2;
    }

    public double getDensity() { // метод для получения плотности
        if (getMaxCountOfEdgesInPresentGraph() == 0) {
            return 0.0;
        }
        return (double) countOfEdges / getMaxCountOfEdgesInPresentGraph();
    }

    @Override
    public String toString() {
        return "CurrentGraph {countOfTops = " + countOfTops + ", countOfEdges = " + countOfEdges + ", oriented = " + oriented +
                ", weighted = " + weighted + ", density = " + String.format("%.4f", getDensity()) + "}";
    }





}
