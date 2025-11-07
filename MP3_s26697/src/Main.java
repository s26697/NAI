import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static ArrayList<Calculation> test, training;
    public static HashMap<String, Perceptron> identifiers;

    public static void main(String[] args) {

        test = IO.parse("data/Test");
        training = IO.parse("data/Train");
        identifiers = setIdentifiers();

        for (int i = 0; i < 10000; i++)
            for (Calculation trainingObs : training)
                for (Map.Entry<String, Perceptron> entry : identifiers.entrySet())
                    entry.getValue().learn(trainingObs, trainingObs.getLanguage(), entry.getKey());

        for (Calculation testObs : test) {
            int counter =0;
            for (Map.Entry<String, Perceptron> entry : identifiers.entrySet()){

                if (entry.getValue().evaluate(testObs) == 1) {
                    System.out.println(testObs.getLanguage() + " -> " + entry.getKey());
                    break;
                }
                counter++;
                if(counter == identifiers.size()) {
                    System.out.println(testObs.getLanguage() + "-> failed to evaluate leanguage ");
                    break;
                }

            }
        }

        // ui

        Scanner scanner = new Scanner(System.in);

        while(true) {


            System.out.println("Enter text to identify its language:");
            String inputText = scanner.nextLine();







                int counter = 0;
                for (Map.Entry<String, Perceptron> entry : identifiers.entrySet()) {
                    if (entry.getValue().evaluate(new Calculation("Unknown", inputText)) == 1) {
                        System.out.println("Unknown -> " + entry.getKey());
                        break;
                    }

                    if (counter == identifiers.size()) {
                        System.out.println("failed to evaluate");
                        break;
                    }
                    counter++;
                }

        }

    }



    private static HashMap<String, Perceptron> setIdentifiers() {
        HashMap<String, Perceptron> identifiers = new HashMap<>();
        for (Calculation calculation : training)
            identifiers.put(calculation.getLanguage(), new Perceptron());
        return identifiers;
    }



}
// todo UI




