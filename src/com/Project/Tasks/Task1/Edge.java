package com.Project.Tasks.Task1;

public class Edge {
    private int start;
    private int finish;
    private int weight; // если невзвешенный граф, то вес просто сбрасываю в 1 для всех ребер

    public Edge(int start, int finish, int weight) {
        this.start = start;
        this.finish = finish;
        this.weight = weight;
    }

    public int getStart() {
        return start;
    }

    public int getFinish() {
        return finish;
    }

    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "start: " + this.start + " finish: " + this.finish + " weight: " + this.weight;
    }
}
