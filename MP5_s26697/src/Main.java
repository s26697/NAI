import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        // aktualne parametry( 3 "Data/Test.csv" )
        boolean endloop = false;
        int k = Integer.parseInt((args[0]));
        String DataSetPath = args[1];

        ArrayList<Wektor> DataSet = new ArrayList<>(); // inicjaliacja list
        ArrayList<Wektor> WorkingDataSet = new ArrayList<>();
        HashMap<Integer, double[]> Centroids = new HashMap<>();

        IO.CreateDataList(DataSetPath, DataSet, k); // wypelnienie danymi

        Calculation.calculateCentroids(DataSet,Centroids,k); // stworzenie pierwszych centroidów


       while(!endloop){

           WorkingDataSet = DataSet;
           double oldE = 0;
           double NewE = 0;
           Calculation.CalculateLabels(WorkingDataSet,Centroids); // przydzielenie nowych etykiet w kazdej iteracji

            oldE =Calculation.CalculateE(DataSet,Centroids);

           Calculation.calculateCentroids(WorkingDataSet,Centroids,k); // obliczenie nowych centroidów

            NewE = Calculation.CalculateE(WorkingDataSet,Centroids);

            DataSet = WorkingDataSet;

            printGroups(DataSet,k);
           System.out.println("E = " + NewE);

            if(oldE == NewE) {
                endloop = true;
            }

       }


       

    }

    public static void printGroups(ArrayList<Wektor> DataSet, int k){
        int[] labels = new int[k];

        for(Wektor w: DataSet){
           labels[w.getLabel()] += 1;
        }

        System.out.println("Group    count");
        for (int i=0; i< labels.length;i++){
            System.out.println(i + "         " + labels[i]);
        }

    }





}