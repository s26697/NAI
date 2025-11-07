import java.util.Arrays;

public class Perceptron {
    private double alpha = Math.random();
    private double theta = Math.random();
    private double[] weights;

    public Perceptron() {
        weights = fillRandom();
    }

    private double[] fillRandom() {
        double[] array = new double[26];
        Arrays.fill(array, (Math.random()*2)-1);
        return array;
    }

    public int evaluate(Calculation calculation) {
        double net = theta;

        for (int i = 0; i < calculation.getAttributes().length; i++)
            net += calculation.getAttributes()[i] * weights[i];

        return (net >= 0? 1:0);
    }

    public void learn(Calculation calculation, String writtenLabel, String actualLabel) {
        int d = writtenLabel.equals(actualLabel)? 1:0;
        int y = evaluate(calculation);
        int error = d - y;

        for (int i = 0; i < weights.length; i++)
            weights[i] += alpha * error * calculation.getAttributes()[i];

        theta += error * alpha;
    }


}