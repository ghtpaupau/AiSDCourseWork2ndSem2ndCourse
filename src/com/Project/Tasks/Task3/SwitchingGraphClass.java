package com.Project.Tasks.Task3;

import com.Project.Tasks.Task1.Edge;

import java.util.*;

public class SwitchingGraphClass {
    private int startCountOfTops; // кол0во исходных вершин
    private int countOfTops; // количество всех вершин у switching graph (начальные + верхние + нижние)
    private int countOfEdges;
    private List<Map<Integer, Integer>> graphInList; // лист мап для всех ребер switching graph

    public SwitchingGraphClass(int startCountOfTops, int countOfTops) {
        this.startCountOfTops = startCountOfTops;
        this.countOfTops = countOfTops;
        this.countOfEdges = 0;
        this.graphInList = new ArrayList<>();
        for (int i = 0; i < countOfTops; i++) {
            graphInList.add(new LinkedHashMap<>());
        }
    }

    public boolean addEdge(int start, int finish, int weight) {
        Integer oldWeight = graphInList.get(start).get(finish);
        if (oldWeight == null) { // просто проверяю наличие ребра в листе мап, если не было, то кидаю туда ребро
            graphInList.get(start).put(finish, weight);
            countOfEdges++;
            return true;
        }
        // если такое ребро уже есть, то оставляю меньший вес (для безопасности обходов)
        if (weight < oldWeight) {
            graphInList.get(start).put(finish, weight);
        }
        return false;
    }

    public Map<Integer, Integer> getNeighborTops(int top) {
        return Collections.unmodifiableMap(graphInList.get(top));
    }

    public List<Edge> getEdges() {
        List<Edge> edges = new ArrayList<>();
        for (int start = 0; start < countOfTops; start++) {
            for (Map.Entry<Integer, Integer> entry : graphInList.get(start).entrySet()) {
                int finish = entry.getKey();
                int weight = entry.getValue();
                edges.add(new Edge(start, finish, weight));
            }
        }
        return edges;
    }

    public boolean isStartTop(int top) { // метод для того, чтобы понять: вершина из исходного графа
        // или она вспомогательная
        return top >= 0 && top < startCountOfTops;
    }

    public int getStartCountOfTops() {
        return startCountOfTops;
    }

    public int getCountOfTops() {
        return countOfTops;
    }

    public int getCountOfEdges() {
        return countOfEdges;
    }

    @Override
    public String toString() {
        return "SwitchingGraph {" + "startCountOfTops = " + startCountOfTops + ", countOfTops = " + countOfTops +
                ", countOfEdges = " + countOfEdges + '}';
    }






}