package com.Project.Tasks.Task2;

import com.Project.Tasks.Task1.MyGraphClass;

import java.util.*;

public class DAGCompressorClass {
    // для проверки, что есть все ребра из всех вершин одного кластера в другой
    private static class FullBlockInformation {
        private boolean full;
        private int weight;

        private FullBlockInformation(boolean full, int weight) {
            this.full = full;
            this.weight = weight;
        }
    }

    // в методе делю граф на блоки с фикс размером (размер блока должен быть > 0)
    public static DAGCompressionClass compressBlocks(MyGraphClass myGraphClass, int blockSize) {
        int countOfTops = myGraphClass.getCountOfTops();
        DAGCompressionClass compression = new DAGCompressionClass(countOfTops,
                myGraphClass.isWeighted(), myGraphClass.isOriented());

        List<List<Integer>> blocks = buildBlocks(countOfTops, blockSize);
        // если блок из одной вершины, то использую саму исходную вершину
        // если блок из нескольких вершин, то создаю новый кластер
        List<Integer> blockComponents = new ArrayList<>(); // список для хранения вершин из V', то есть
        // храню вершину-кластер для каждого блока
        for (List<Integer> block : blocks) {
            if (block.size() == 1) {
                blockComponents.add(block.get(0));
            } else {
                int clusterTop = compression.addCluster(block); // тут добавил всю инфу о новом кластере в самом addCluster
                blockComponents.add(clusterTop);
            }
        }
        // для уже обработанных ребер из исходного графа, чтобы потом случайно не добавить их как одиночные сжатые
        Set<EdgeKey> coveredEdges = new HashSet<>();
        // сжимаю полные блоки
        for (int blockStartIndex = 0; blockStartIndex < blocks.size(); ++blockStartIndex) {
            for (int blockFinishIndex = 0; blockFinishIndex < blocks.size(); ++blockFinishIndex) {
                if (blockStartIndex == blockFinishIndex) {
                    continue;
                }

                List<Integer> startBlock = blocks.get(blockStartIndex);
                List<Integer> finishBlock = blocks.get(blockFinishIndex);

                FullBlockInformation information = checkFullBlock(myGraphClass, startBlock, finishBlock);

                if (information.full) {
                    int startComponent = blockComponents.get(blockStartIndex);
                    int finishComponent = blockComponents.get(blockFinishIndex);
                    // кидаю две кластерных вершины в список сжатых ребер
                    compression.addCompressedEdge(startComponent, finishComponent, information.weight);
                    // кидаю в список покрытые сжатием ребра из исходного
                    saveBlockEdgesAsCovered(startBlock, finishBlock, coveredEdges);
                }
            }
        }
        // все не вошедшие в сжатые блоки ребра добавляю как одиночные сжатые ребра
        addUncoveredEdgesAsSingleCompressedEdges(myGraphClass, compression, coveredEdges);
        return compression;
    }

    private static List<List<Integer>> buildBlocks(int countOfTops, int blockSize) {
        List<List<Integer>> blocks = new ArrayList<>();
        for (int start = 0; start < countOfTops; start += blockSize) {
            List<Integer> block = new ArrayList<>();
            int finish = Math.min(start + blockSize, countOfTops);
            for (int top = start; top < finish; ++top) {
                block.add(top);
            }
            blocks.add(block);
        }
        return blocks;
    }

    private static FullBlockInformation checkFullBlock(MyGraphClass myGraphClass, List<Integer> startBlock,
            List<Integer> finishBlock) {
        Integer commonWeight = null;
        for (int start : startBlock) {
            for (int finish : finishBlock) {
                if (start == finish) {
                    return new FullBlockInformation(false, 1);
                }
                if (!myGraphClass.hasEdge(start, finish)) {
                    return new FullBlockInformation(false, 1);
                }

                int currentWeight = myGraphClass.getWeight(start, finish);

                if (commonWeight == null) {
                    commonWeight = currentWeight;
                } else if (myGraphClass.isWeighted() && currentWeight != commonWeight) {
                    return new FullBlockInformation(false, 1);
                }
            }
        }

        if (commonWeight == null) {
            return new FullBlockInformation(false, 1);
        }

        return new FullBlockInformation(true, commonWeight);
    }

    private static void saveBlockEdgesAsCovered(List<Integer> startBlock, List<Integer> finishBlock,
                                                Set<EdgeKey> coveredEdges) {
        for (int start : startBlock) {
            for (int finish : finishBlock) {
                coveredEdges.add(new EdgeKey(start, finish));
            }
        }
    }

    // докидываю остатки ребер, обрабатываю их как одиночные сжатые
    private static void addUncoveredEdgesAsSingleCompressedEdges(MyGraphClass myGraphClass, DAGCompressionClass compression,
                                                                 Set<EdgeKey> coveredEdges) {
        int countOfTops = myGraphClass.getCountOfTops();
        for (int start = 0; start < countOfTops; ++start) {
            for (Map.Entry<Integer, Integer> entry : myGraphClass.getNeighboringTops(start).entrySet()) {
                int finish = entry.getKey();
                int weight = entry.getValue();
                EdgeKey edgeKey = new EdgeKey(start, finish);
                if (!coveredEdges.contains(edgeKey)) {
                    compression.addCompressedEdge(start, finish, weight);
                    coveredEdges.add(edgeKey);
                }
            }
        }
    }





}