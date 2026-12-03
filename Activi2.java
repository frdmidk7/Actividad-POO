import java.util.ArrayList;
import java.util.Scanner;

public class Activi2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> listaNombres = new ArrayList<>();

        int i = 1;
        while (i <= 4) {
            System.out.print("Nombre " + i + ": ");
            String dato = sc.nextLine();
            listaNombres.add(dato);
            i++;
        }

        listaNombres.remove(2);

        System.out.println("Nombres que quedaron:");
        for (String persona : listaNombres) {
            System.out.println("- " + persona);
        }

        sc.close();
    }
}