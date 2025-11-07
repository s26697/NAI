import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        int k = Integer.parseInt((args[0]));
        String trainSetName = args[1]; //Cała ścieżka do plików
        String testSetName = args[2];

        boolean cmd = true;  // true jeżeli chcess włączyć konsolową część programu


        // stworzenie tabel na podstawie danych
        Wektor.trainSetCreate(trainSetName);
        Wektor.testSetCreate(testSetName);

        Wektor.compute(k, Wektor.outputListTrain, Wektor.inputListTest);  //przetworzenie danych
       Wektor.read(Wektor.outputListTest); // wyświetlenie wyników
        System.out.println("dokładność " + Wektor.precisionGet() + "%"); // wyświetlenie dokładności


        if (cmd) {


            System.out.print("\nProgram zakończył podstawowe dzałanie." +
                    "\nJezeli chcesz zakończyć działanie programu wyślij: s\n" +
                    "Jeżeli chcesz zaklasyfikować pojedyńczy wektor na wyślij go w następującej formie:\n" +
                    "double;double;double;double: ");


            while (true) {
                Scanner scanner = new Scanner(System.in);
                String inputString = scanner.nextLine();

                if (inputString.equals("s") || inputString.equals("S") ) {break;}

                Wektor.ConsoleHandler(k, inputString, Wektor.outputListTrain);


            }

        }

    }
}