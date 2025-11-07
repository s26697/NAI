import java.io.*;

import java.util.*;


public class Wektor {

    public static ArrayList<Wektor> outputListTrain = new ArrayList<>();

    public static ArrayList<Wektor> inputListTest = new ArrayList<>();

    public static ArrayList<Wektor> outputListTest = new ArrayList<>();

    private String atrybut;
    private double[] pozycja;


    Wektor(double[] pozycja, String atrybut) {
        this.atrybut = atrybut;
        this.pozycja = pozycja;

    }

    public static void trainSetCreate(String filename) throws IOException {
        File file = new File(filename);
        BufferedReader br = new BufferedReader(new FileReader(file));

        ArrayList<List<String>> lines = new ArrayList<>();

        String line = br.readLine();

        while (line != null) {
            String[] values = line.split(";");
            lines.add(Arrays.asList(values));
            line = br.readLine();
        }

        for (int i = 0; i < lines.size(); i++) {
            String attr = "";
            double[] pos = new double[lines.get(i).size() - 1];
            for (int j = 0; j < lines.get(i).size() - 1; j++) {
                pos[j] = Double.parseDouble(lines.get(i).get(j));
            }
            attr = lines.get(i).get(lines.get(i).size() - 1);

            outputListTrain.add(new Wektor(pos, attr));
        }
    }

    public static void ConsoleHandler(int k, String s, ArrayList<Wektor> trainarray){
        s += "null";
        String[] values = s.split(";");

            String attr = "";
            double[] pos = new double[values.length - 1];
            for (int j = 0; j < values.length - 1; j++) {
                pos[j] = Double.parseDouble(values[j]);
            }
            attr = values[values.length - 1];

            ArrayList<Wektor> testarray = new ArrayList<>();
            testarray.add(new Wektor(pos, attr));


            //zmodyfikowane compute
        for (Wektor wektor1 : testarray) {
            Wektor[] kclosest = new Wektor[k];
            double[] maxd = new double[k];
            Arrays.fill(maxd, Double.MAX_VALUE);
            String outArg = "";

            for (Wektor wektor2 : trainarray) {


                for (int i = 0; i < k; i++) {

                    if ( euklidesDistance(wektor1.pozycja, wektor2.pozycja) < maxd[i]) {
                        maxd[i] = euklidesDistance(wektor1.pozycja, wektor2.pozycja);
                        kclosest[i] = wektor2;
                        break;
                    }

                }

            }

            outArg = getMaxKey(kclosest);
            System.out.println(Arrays.toString(wektor1.pozycja) + " " + outArg);
        }


    }


    public static void testSetCreate(String filename) throws IOException {
        File file = new File(filename);
        BufferedReader br = new BufferedReader(new FileReader(file));

        ArrayList<List<String>> lines = new ArrayList<>();

        String line = br.readLine();

        while (line != null) {
            String[] values = line.split(";");
            lines.add(Arrays.asList(values));
            line = br.readLine();
        }

        for (int i = 0; i < lines.size(); i++) {
            String attr = "";
            double[] pos = new double[lines.get(i).size() - 1];
            for (int j = 0; j < lines.get(i).size() - 1; j++) {
                pos[j] = Double.parseDouble(lines.get(i).get(j));
            }
            attr = lines.get(i).get(lines.get(i).size() - 1);

            inputListTest.add(new Wektor(pos, attr));
        }

    }

    public static void compute(int k, ArrayList<Wektor> trainarray, ArrayList<Wektor> testarray) {


        for (Wektor wektor1 : testarray) {
            Wektor[] kclosest = new Wektor[k];
            double[] maxd = new double[k];
            Arrays.fill(maxd, Double.MAX_VALUE);
            String outArg = "";

            for (Wektor wektor2 : trainarray) {


                for (int i = 0; i < k; i++) {

                    if ( euklidesDistance(wektor1.pozycja, wektor2.pozycja) < maxd[i]) {
                        maxd[i] = euklidesDistance(wektor1.pozycja, wektor2.pozycja);
                        kclosest[i] = wektor2;
                        break;
                    }

                }

            }


            outArg = getMaxKey(kclosest);
            outputListTest.add(new Wektor(wektor1.pozycja, outArg));
        }



    }

    public static double precisionGet(){
        double counter = 0;
        double counterTrue = 0;

        for (int i = 0; i < inputListTest.size(); i++) {
            counter++;
            if (inputListTest.get(i).atrybut.equals(outputListTest.get(i).atrybut)) {
                counterTrue++;
            }
        }


       return (counterTrue / counter * 100);
    }


    private static String getMaxKey(Wektor[] kclosest) {
        Map<String, Integer> wystapienia = new HashMap<>();
        for (Wektor x : kclosest) {
            if (x != null) {
                wystapienia.put(x.atrybut, wystapienia.getOrDefault(x.atrybut, 0) + 1);
            }
        }

        return wystapienia.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }


    public static Double euklidesDistance(double[] a, double[] b) {
        double result = 0.0;
        for (int i = 0; i < a.length; i++) {

            result += Math.pow(a[i] - b[i], 2);

        }
        return Math.sqrt(result);
    }

    public static void read(ArrayList<Wektor> x) {
        for (Wektor wektor : x) {
            System.out.println("Pozycja: " + Arrays.toString(wektor.pozycja) +
                    ", Atrybut: " + wektor.atrybut);
        }
    }




}

