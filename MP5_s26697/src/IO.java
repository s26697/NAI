import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IO {
    public static void CreateDataList(String filename, ArrayList<Wektor> arr, int k) throws IOException {
        File file = new File(filename);
        BufferedReader br = new BufferedReader(new FileReader(file));

        ArrayList<List<String>> lines = new ArrayList<>();

        String line = br.readLine();

        while (line != null) {
            String[] values = line.split(",");
            lines.add(Arrays.asList(values));
            line = br.readLine();
        }

        for (int i = 0; i < lines.size(); i++) {

            double[] atributes = new double[lines.get(i).size()];
            for (int j = 0; j < lines.get(i).size() ; j++) {
                atributes[j] = Double.parseDouble(lines.get(i).get(j));
            }


            arr.add(new Wektor(atributes, k));
        }
    }


}
