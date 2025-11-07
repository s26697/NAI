import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Calculation {







    public static void calculateCentroids(ArrayList<Wektor> DataSet, HashMap<Integer, double[]> Centroids , int k){

        for (int i = 0; i < k; i++) {
          ArrayList<Wektor> tmpArr = Wektor.getWektorAtLabel( DataSet, i);
            int wektorCount=0;
            double[] centroid = new double[Wektor.getWektorLenght(tmpArr)];

            for (Wektor w: tmpArr) {
                wektorCount++;
                for (int j=0; j<centroid.length;j++){
                    centroid[j] += Wektor.getAttributes(w)[j];
                }
            }

            for (int j=0; j<centroid.length;j++){
                centroid[j] = centroid[j]/wektorCount;
            }

            Centroids.put(i, centroid);

        }

    }


    public static double CalculateDistanceFromCentroids (Wektor w, double[] centroid) {
        double[] attr = Wektor.getAttributes(w);
        double distance = 0;

        for(int i =0; i< attr.length; i++){
            distance += Math.pow( (attr[i] - centroid[i]), 2 );
        }

        return distance;
    }

    public static void CalculateLabels (ArrayList<Wektor> DataSet, HashMap<Integer, double[]> Centroids){

        for(Wektor w:DataSet){
           double returndistance = 100000000;
           double distance = 0;

           for(Map.Entry<Integer, double[]> entry: Centroids.entrySet()){

               distance = CalculateDistanceFromCentroids(w, entry.getValue());

               if(distance < returndistance){
                   returndistance = distance;
                   w.setLabel(entry.getKey());
               }

            }

        }

    }

    public static double CalculateE(ArrayList<Wektor> DataSet, HashMap<Integer, double[]> Centroids){
        double distance = 0;

        for(Wektor w: DataSet){
            distance += CalculateDistanceFromCentroids(w, Centroids.get(w.getLabel()));
        }

        return distance;
    }





}
