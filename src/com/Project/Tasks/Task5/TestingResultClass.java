package com.Project.Tasks.Task5;

import java.util.Locale;

public class TestingResultClass {
    private String graphType;
    private int n;
    private int m;
    private double density;
    private int compressionTops;
    private int clusterEdges;
    private int compressedEdges;
    private int compressionSize;
    private int switchingTops;
    private int switchingEdges;
    private double generationMs;
    private double compressionMs;
    private double switchingGraphMs;
    private double dfsMs;
    private double bfsMs;
    private double dijkstraMs;
    private double memoryMb;

    public TestingResultClass(String graphType, int n, int m, double density,
            int compressionTops, int clusterEdges, int compressedEdges, int compressionSize,
            int switchingTops, int switchingEdges, double generationMs, double compressionMs,
            double switchingGraphMs, double dfsMs, double bfsMs, double dijkstraMs,
            double memoryMb) {
        this.graphType = graphType;
        this.n = n;
        this.m = m;
        this.density = density;
        this.compressionTops = compressionTops;
        this.clusterEdges = clusterEdges;
        this.compressedEdges = compressedEdges;
        this.compressionSize = compressionSize;
        this.switchingTops = switchingTops;
        this.switchingEdges = switchingEdges;
        this.generationMs = generationMs;
        this.compressionMs = compressionMs;
        this.switchingGraphMs = switchingGraphMs;
        this.dfsMs = dfsMs;
        this.bfsMs = bfsMs;
        this.dijkstraMs = dijkstraMs;
        this.memoryMb = memoryMb;
    }

    public static String helpingMethod() {
        return "graphType; n; m; density; V'; A; E'; compressionSize; V''; E'';" +
                " generationMs; compressionMs; switchingGraphMs; dfsMs; bfsMs; dijkstraMs; memoryMb";
    }

    public String printInfo() {
        return String.format(
                Locale.US,
                "%s; %d; %d; %.6f; %d; %d; %d; %d; %d; %d; %.3f; %.3f; %.3f; %.3f; %.3f; %.3f; %.3f",
                graphType,
                n,
                m,
                density,
                compressionTops,
                clusterEdges,
                compressedEdges,
                compressionSize,
                switchingTops,
                switchingEdges,
                generationMs,
                compressionMs,
                switchingGraphMs,
                dfsMs,
                bfsMs,
                dijkstraMs,
                memoryMb
        );
    }

    @Override
    public String toString() {
        return printInfo();
    }
}