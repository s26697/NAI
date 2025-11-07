import java.util.ArrayList;

public class Wektor {

    private double[] attributes;

    private int label;


    Wektor(double[] attributes, int k ){
        this.attributes = attributes;

        this.label = (int) ( Math.random() * k);

    }

    public static ArrayList<Wektor> getWektorAtLabel(ArrayList<Wektor> DataSet, int label){
        ArrayList<Wektor> LabeledArray = new ArrayList<>();
        for (Wektor w: DataSet) {
            if (w.label == label){
                LabeledArray.add(w);
            }
        }

        return LabeledArray;
    }


   public static int getWektorLenght(ArrayList<Wektor> arr){
        Wektor w = arr.get(0);

        return w.attributes.length;
   }




    public static void read(Wektor wektor){
        System.out.print("Attributes: ");
        for (Double attribute: wektor.attributes) {

            System.out.print(attribute + " ");
        }
        System.out.println("Label: " + wektor.label);
    }

    public static double[] getAttributes(Wektor w){
        return w.attributes;
    }

    public  void setLabel(int label){
        this.label = label;
    }

    public int getLabel(){
        return this.label;
    }
}
