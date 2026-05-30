package com.Project.Tasks.Task6;

import com.Project.Tasks.Task1.Edge;
import com.Project.Tasks.Task1.MyGraphClass;
import com.Project.Tasks.Task2.DAGCompressionClass;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class GraphVisualizationClass {
    public static void saveOriginalGraphToDot(MyGraphClass myGraphClass, String filePath) {
        StringBuilder builder = new StringBuilder();
        if (myGraphClass.isOriented()) {
            builder.append("digraph OriginalGraph {\n");
            builder.append("    rankdir=LR;\n");
        } else {
            builder.append("myGraphClass OriginalGraph {\n");
            builder.append("    layout=neato;\n");
        }
        builder.append("    node [shape=circle, style=filled, fillcolor=white];\n");
        for (int top = 0; top < myGraphClass.getCountOfTops(); top++) {
            builder.append("    ")
                    .append(top)
                    .append(" [label=\"")
                    .append(top)
                    .append("\"];\n");
        }
        String edgeSymbol = myGraphClass.isOriented() ? " -> " : " -- ";
        for (Edge edge : myGraphClass.getEdges()) {
            builder.append("    ")
                    .append(edge.getStart())
                    .append(edgeSymbol)
                    .append(edge.getFinish());

            if (myGraphClass.isWeighted()) {
                builder.append(" [label=\"")
                        .append(edge.getWeight())
                        .append("\"]");
            }

            builder.append(";\n");
        }
        builder.append("}\n");
        writeToFile(filePath, builder.toString());
    }

    public static void saveDAGCompressionToDot(DAGCompressionClass compression, String filePath) {
        StringBuilder builder = new StringBuilder();
        builder.append("digraph DAGCompression {\n");
        builder.append("    rankdir=LR;\n");
        builder.append("    node [style=filled];\n");
        int startCountOfTops = compression.getStartCountOfTops();
        int countOfCompressionTops = compression.getCountOfCompressionTops();
        // исходные вершины
        for (int top = 0; top < startCountOfTops; top++) {
            builder.append("    ")
                    .append(top)
                    .append(" [shape=circle, fillcolor=white, label=\"")
                    .append(top)
                    .append("\"];\n");
        }
        // а тут кластерные вершины
        for (int top = startCountOfTops; top < countOfCompressionTops; top++) {
            builder.append("    ")
                    .append(top)
                    .append(" [shape=box, fillcolor=lightgray, label=\"C")
                    .append(top)
                    .append("\"];\n");
        }

        for (Edge edge : compression.getClusterEdges()) {
            builder.append("    ")
                    .append(edge.getStart())
                    .append(" -> ")
                    .append(edge.getFinish())
                    .append(" [style=dashed, color=gray, label=\"A\"];\n");
        }
        // сжатые ребра
        for (Edge edge : compression.getCompressedEdges()) {
            builder.append("    ")
                    .append(edge.getStart())
                    .append(" -> ")
                    .append(edge.getFinish())
                    .append(" [style=bold, color=red, penwidth=2");

            if (compression.isWeighted()) {
                builder.append(", label=\"E', w=")
                        .append(edge.getWeight())
                        .append("\"");
            } else {
                builder.append(", label=\"E'\"");
            }
            builder.append("];\n");
        }
        builder.append("}\n");
        writeToFile(filePath, builder.toString());
    }

    public static void remakeDotToPng(String dotFilePath, String pngFilePath) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(
                    "dot",
                    "-Tpng",
                    dotFilePath,
                    "-o",
                    pngFilePath
            );
            processBuilder.redirectErrorStream(true);
            Process process = processBuilder.start();
            int exitCode = process.waitFor();
        } catch (IOException exception) {
            System.out.println("ошибка: " + exception.getMessage());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }

    private static void writeToFile(String filePath, String content) {
        try {
            Path path = Path.of(filePath);
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            Files.writeString(path, content, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }


}