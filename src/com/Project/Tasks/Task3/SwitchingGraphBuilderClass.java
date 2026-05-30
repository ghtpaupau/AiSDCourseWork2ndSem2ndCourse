package com.Project.Tasks.Task3;

import com.Project.Tasks.Task1.Edge;
import com.Project.Tasks.Task2.DAGCompressionClass;

public class SwitchingGraphBuilderClass {
    public static SwitchingGraphClass buildSwitchingGraph(DAGCompressionClass dagCompressionClass) {
        int startCountOfTops = dagCompressionClass.getStartCountOfTops();
        int countOfCompressionTops = dagCompressionClass.getCountOfCompressionTops();
        int countOfClusterTops = dagCompressionClass.getCountOfAdditionalClusterTops();
        // начальные вершины не дублируются, для каждой кластерной вершины добавляю нижнюю копию
        int countOfSwitchingTops = countOfCompressionTops + countOfClusterTops;
        SwitchingGraphClass switchingGraph = new SwitchingGraphClass(startCountOfTops, countOfSwitchingTops);
        // верхние cluster edges и вес 0
        for (Edge clusterEdge : dagCompressionClass.getClusterEdges()) {
            int start = getUpperTop(clusterEdge.getStart());
            int finish = getUpperTop(clusterEdge.getFinish());
            switchingGraph.addEdge(start, finish, 0);
        }
        // нижние cluster edges зеркальные и вес 0
        for (Edge clusterEdge : dagCompressionClass.getClusterEdges()) {
            int start = getLowerTop(clusterEdge.getFinish(), startCountOfTops, countOfCompressionTops);
            int finish = getLowerTop(clusterEdge.getStart(), startCountOfTops, countOfCompressionTops);
            switchingGraph.addEdge(start, finish, 0);
        }
        // switching edges от lower (start) к upper (finish)
        for (Edge compressedEdge : dagCompressionClass.getCompressedEdges()) {
            int start = getLowerTop(compressedEdge.getStart(), startCountOfTops, countOfCompressionTops);
            int finish = getUpperTop(compressedEdge.getFinish());
            int weight = compressedEdge.getWeight();
            switchingGraph.addEdge(start, finish, weight);
        }

        return switchingGraph;
    }

    private static int getUpperTop(int compressionTop) {
        return compressionTop;
    }

    private static int getLowerTop(int compressionTop, int startCountOfTops, int countOfCompressionTops) {
        // у исходных вершин нет отдельной нижней копии
        if (compressionTop < startCountOfTops) {
            return compressionTop;
        }
        // у кластерной вершины отдельная нижняя копия
        return countOfCompressionTops + (compressionTop - startCountOfTops);
    }




}