package com.Project.Tasks.Task6;

import com.Project.Tasks.Task1.GraphGeneratorClass;
import com.Project.Tasks.Task1.MyGraphClass;
import com.Project.Tasks.Task2.DAGCompressionClass;
import com.Project.Tasks.Task2.DAGCompressorClass;

public class RandomGraphTest {
    public static void main(String[] args) {
        int blockSize = 30;
        MyGraphClass myGraphClass = GraphGeneratorClass.generateDenseGraph(20, 0.7,
                true, true, 1, 10, 50
        );
        DAGCompressionClass compression = DAGCompressorClass.compressBlocks(myGraphClass, blockSize);
        String originalInDotFormat = "visualization/originalGraphRandom.dot";
        String compressedInDotFormat = "visualization/dagCompressionRandom.dot";
        String originalInPngFormat = "visualization/originalGraphRandom.png";
        String compressedInPngFormat = "visualization/dagCompressionRandom.png";
        GraphVisualizationClass.saveOriginalGraphToDot(myGraphClass, originalInDotFormat);
        GraphVisualizationClass.saveDAGCompressionToDot(compression, compressedInDotFormat);
        GraphVisualizationClass.remakeDotToPng(originalInDotFormat, originalInPngFormat);
        GraphVisualizationClass.remakeDotToPng(compressedInDotFormat, compressedInPngFormat);
        System.out.println();
        System.out.println("Исходный рандомный плотный граф:");
        System.out.println(myGraphClass);
        System.out.println();
        System.out.println("DAG-сжатие:");
        System.out.println(compression);
    }

}
