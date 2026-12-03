import java.util.HashMap;
import java.util.Scanner;

public class Activi3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> paisesYCapitales = new HashMap<>();

        paisesYCapitales.put("Colombia", "Bogotá");
        paisesYCapitales.put("Brasil", "Brasilia");
        paisesYCapitales.put("México", "Ciudad de México");
        paisesYCapitales.put("Ecuador", "Quito");

        System.out.println("1. Ver capital de Colombia");
        System.out.println("2. Buscar otro país");
        System.out.print("Elige una opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();

        if (opcion == 1) {
            System.out.println("Capital de Colombia: " + paisesYCapitales.get("Colombia"));
        } else {
            System.out.print("Escribe el nombre del país: ");
            String buscado = sc.nextLine();
            String capital = paisesYCapitales.get(buscado);

            if (capital != null) {
                System.out.println("Su capital es: " + capital);
            } else {
                System.out.println("Ese país no está en la lista.");
            }
        }

        sc.close();
    }
}