package patterns.TemplateMethoddesign;

import Application.demo;

abstract class ModelTrainer {
    public final void trainPipeline(String dataPath) {
        loadData(dataPath);
        preprocessData();
        trainModel();
        evaluateModel();
        saveModel();
    }

    protected void loadData(String path) {
        System.out.println("[Common] Loading dataset from " + path);
    }

    protected void preprocessData() {
        System.out.println("[Common] Splitting into train/test and normalizing");
    }

    protected abstract void trainModel();

    protected abstract void evaluateModel();

    protected void saveModel() {
        System.out.println("[Common] Saving model to disk as default format");
    }
}

class NeuralNetwork extends ModelTrainer {
    @Override
    protected void trainModel() {
        System.out.println("[NeuralNetwork] Training Neural Network for 100 epochs");
    }

    @Override
    protected void evaluateModel() {
        System.out.println("[NeuralNetwork] Evaluating accuracy and loss on validation set");
    }

    @Override
    protected void saveModel() {
        System.out.println("[NeuralNetwork] Serializing network weights to .h5 file");
    }
}

class DecisionTree extends ModelTrainer {
    @Override
    protected void trainModel() {
        System.out.println("[DecisionTree] Building decision tree with max_depth = 4");
    }

    @Override
    protected void evaluateModel() {
        System.out.println("[DecisionTree] Computing classification report (precision/recall)");
    }
}

public class TemplateMethodDesignPattern {
    public static void main(String[] args) {
        ModelTrainer nnTariner = new NeuralNetwork();
        nnTariner.trainPipeline("data/file");

        ModelTrainer dtTrainer = new DecisionTree();
        dtTrainer.trainPipeline("data/logs.csv");
    }
}