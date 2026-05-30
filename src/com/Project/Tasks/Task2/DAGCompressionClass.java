package com.Project.Tasks.Task2;

import com.Project.Tasks.Task1.Edge;
import java.util.*;


public class DAGCompressionClass {
    private int startCountOfTops; // кол-во начальных вершин (это V)
    private int countOfCompressionTops; // общее кол-во вершин (начальные + дополнительные кластерные) это V'
    private boolean weighted;
    private boolean oriented;
    private List<Edge> clusterEdges; // кластерные ребра (в общем их связь с обычными) это A
    private List<Edge> compressedEdges; // сжатые ребра, связь между кластерными вершинами (это E')
    private Map<Integer, List<Integer>> checkClusters; // мапа для хранения вершин, с которыми связана кластерная вершина

    public DAGCompressionClass(int startCountOfTops, boolean weighted, boolean oriented) {
        this.startCountOfTops = startCountOfTops;
        this.countOfCompressionTops = startCountOfTops;
        this.weighted = weighted;
        this.oriented = oriented;
        this.clusterEdges = new ArrayList<>();
        this.compressedEdges = new ArrayList<>();
        this.checkClusters = new LinkedHashMap<>();
        // исходная вершина является изначально кластером из одной вершины: C(0) = {0}
        for (int currentTop = 0; currentTop < startCountOfTops; currentTop++) {
            checkClusters.put(currentTop, Collections.singletonList(currentTop));
        }
    }

    // добавляю доп. кластерную вершину и ее связи к ней
    public int addCluster(List<Integer> topsInCluster) {
        if (topsInCluster == null || topsInCluster.isEmpty()) {
            throw new IllegalArgumentException("ошибка: кластер на входе пустой");
        }
        int clusterTop = countOfCompressionTops;
        countOfCompressionTops++;
        List<Integer> copyOfClusterList = new ArrayList<>(topsInCluster);
        checkClusters.put(clusterTop, Collections.unmodifiableList(copyOfClusterList));
        // пары кластерной вершины в A
        for (int top : copyOfClusterList) {
            clusterEdges.add(new Edge(clusterTop, top, 0));
        }
        return clusterTop;
    }

    public void addCompressedEdge(int start, int finish, int weight) {
        if (!weighted) {
            weight = 1;
        }
        compressedEdges.add(new Edge(start, finish, weight));
    }

    public List<Integer> getCluster(int compressionTop) {
        if (!checkClusters.containsKey(compressionTop)) {
            throw new IllegalArgumentException("такой кластерной вершины нет: " + compressionTop);
        }
        return checkClusters.get(compressionTop);
    }

    public int getStartCountOfTops() {
        return startCountOfTops;
    }

    public int getCountOfCompressionTops() {
        return countOfCompressionTops;
    }

    public int getCountOfAdditionalClusterTops() { // кол-во доп кластерных вершин
        return countOfCompressionTops - startCountOfTops;
    }

    public boolean isWeighted() {
        return weighted;
    }

    public boolean isOriented() {
        return oriented;
    }

    public List<Edge> getClusterEdges() {
        return Collections.unmodifiableList(clusterEdges);
    }

    public List<Edge> getCompressedEdges() {
        return Collections.unmodifiableList(compressedEdges);
    }

    public int getDAGCompressionSize() { // размер dag сжатия
        return clusterEdges.size() + compressedEdges.size();
    }

    @Override
    public String toString() {
        return "DAGCompression {" + "startCountOfTops = " + startCountOfTops + ", countOfCompressionTops = " +
                countOfCompressionTops + ", additionalClusterTops = " + getCountOfAdditionalClusterTops() +
                ", clusterEdges |A| = " + clusterEdges.size() + ", compressedEdges |E'| = " + compressedEdges.size() +
                ", size |A| + |E'| = " + getDAGCompressionSize() +
                ", oriented: " + oriented + ", weighted: " + weighted + '}';
    }
}