package com.Project.Tasks.Task1;

import java.util.Random;

public class GraphGeneratorClass {
    // генерю разреженный
    public static MyGraphClass generateRareGraph(int countOfTops, int edgesForTop, boolean weighted,
                                                 boolean oriented, int minWeight, int maxWeight, long parameter) {
        // parameter для Random нужно кидать одинаковый, чтобы при генерации на одних и тех же стартовых параметрах
        // генерировался один и тот же граф
        MyGraphClass myGraph = new MyGraphClass(countOfTops, weighted, oriented);
        Random random = new Random(parameter);
        int maxCountOfEdges = myGraph.getMaxCountOfEdgesInPresentGraph();
        int requiredEdges = countOfTops * edgesForTop; // требуется всего ребер
        if (requiredEdges > maxCountOfEdges) {
            requiredEdges = maxCountOfEdges;
        }
        while (myGraph.getCountOfEdges() < requiredEdges) {
            int start = random.nextInt(countOfTops);
            int finish = random.nextInt(countOfTops);
            int weight = getRandomWeight(weighted, minWeight, maxWeight, random);
            myGraph.addEdge(start, finish, weight);
        }
        return myGraph;
    }

    private static int getRandomWeight(boolean weighted, int minWeight, int maxWeight, Random random) {
        if (!weighted) {
            return 1;
        }
        return minWeight + random.nextInt(maxWeight - minWeight + 1);
    }

    // генерю плотный
    public static MyGraphClass generateDenseGraph(int countOfTops, double density, boolean weighted,
            boolean oriented, int minWeight, int maxWeight, long parameter) {
        MyGraphClass myGraph = new MyGraphClass(countOfTops, weighted, oriented);
        Random random = new Random(parameter);
        if (oriented) { // отдельно, потому что у ориентированного нужно проверить все возможные пары, кроме петель
            generateDenseOrientedGraph(myGraph, density, weighted, minWeight, maxWeight, random);
        } else {
            generateDenseNotOrientedGraph(myGraph, density, weighted, minWeight, maxWeight, random);
        }
        return myGraph;
    }

    private static void generateDenseOrientedGraph(MyGraphClass myGraph, double density, boolean weighted,
                                                   int minWeight, int maxWeight, Random random) {
        int countOfTops = myGraph.getCountOfTops();
        for (int start = 0; start < countOfTops; ++start) {
            for (int finish = 0; finish < countOfTops; ++finish) {
                if (start == finish) {
                    continue;
                }
                if (random.nextDouble() < density) { // условие для корректной генерации при данном коэфф плотности
                    int weight = getRandomWeight(weighted, minWeight, maxWeight, random);
                    myGraph.addEdge(start, finish, weight);
                }
            }
        }
    }

    private static void generateDenseNotOrientedGraph(MyGraphClass myGraph, double density, boolean weighted,
            int minWeight, int maxWeight, Random random) {
        int countOfTops = myGraph.getCountOfTops();
        // тут добавляю только пары start < finish один раз, а уже потом в addEdge добавляется зеркальная пара,
        // чтобы неориентированный обработался нормально
        for (int start = 0; start < countOfTops; ++start) {
            for (int finish = start + 1; finish < countOfTops; ++finish) {
                if (random.nextDouble() < density) {
                    int weight = getRandomWeight(weighted, minWeight, maxWeight, random);
                    myGraph.addEdge(start, finish, weight);
                }
            }
        }
    }





}