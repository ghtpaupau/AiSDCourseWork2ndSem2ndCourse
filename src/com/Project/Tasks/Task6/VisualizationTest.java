package com.Project.Tasks.Task6;

import com.Project.Tasks.Task1.MyGraphClass;
import com.Project.Tasks.Task2.DAGCompressionClass;
import com.Project.Tasks.Task2.DAGCompressorClass;

public class VisualizationTest {
    public static void main(String[] args) {

        int countOfTops = 12;
        int blockSize = 3;

        MyGraphClass myGraphClass = generateSmallBlockDenseGraph(countOfTops, blockSize, true);
        DAGCompressionClass compression = DAGCompressorClass.compressBlocks(myGraphClass, blockSize);
        String originalInDotFormat = "visualization/originalGraph.dot";
        String compressedInDotFormat = "visualization/dagCompression.dot";
        String originalInPngFormat = "visualization/originalGraph.png";
        String compressedInPngFormat = "visualization/dagCompression.png";
        GraphVisualizationClass.saveOriginalGraphToDot(myGraphClass, originalInDotFormat);
        GraphVisualizationClass.saveDAGCompressionToDot(compression, compressedInDotFormat);
        GraphVisualizationClass.remakeDotToPng(originalInDotFormat, originalInPngFormat);
        GraphVisualizationClass.remakeDotToPng(compressedInDotFormat, compressedInPngFormat);
        System.out.println();
        System.out.println("Исходный граф:");
        System.out.println(myGraphClass);
        System.out.println();
        System.out.println("DAG-сжатие:");
        System.out.println(compression);
    }

    private static MyGraphClass generateSmallBlockDenseGraph(int countOfTops, int blockSize, boolean weighted) {
        MyGraphClass myGraphClass = new MyGraphClass(countOfTops, weighted, true);
        int countOfBlocks = countOfTops / blockSize;
        for (int startBlock = 0; startBlock < countOfBlocks; ++startBlock) {
            for (int finishBlock = 0; finishBlock < countOfBlocks; ++finishBlock) {
                if (startBlock == finishBlock) { // пропуск ребер в самом блоке
                    continue;
                }
                int weight = 1 + Math.floorMod(startBlock * 31 + finishBlock * 17, 9); // рандом вес от 1 до 9
                // для всех ребер одной пары
                int startFrom = startBlock * blockSize; // первая вершина стартового блока
                int startTo = startFrom + blockSize; // граница конца стартового блока
                int finishFrom = finishBlock * blockSize; // первая вершина конечного блока
                int finishTo = finishFrom + blockSize; // граница конца конечного блока
                for (int start = startFrom; start < startTo; ++start) {
                    for (int finish = finishFrom; finish < finishTo; ++finish) {
                        myGraphClass.addEdge(start, finish, weight);
                    }
                }
            }
        }
        return myGraphClass;
    }




}