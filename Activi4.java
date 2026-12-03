import java.util.Scanner;
 

public class Activi4 {
    
public enum Nivel {
    BASICO,
    INTERMEDIO,
    AVANZADO
}  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Quieres listar los niveles disponibles? (si/no): ");
        String respuesta = sc.nextLine().toLowerCase();

        if (respuesta.equals("si")) {
            Nivel[] todos = Nivel.values();
            for (int i = 0; i < todos.length; i++) {
                System.out.println((i + 1) + ". " + todos[i]);
            }
        } else {
            System.out.println("No se mostraron los niveles.");
        }

        sc.close();
    }
}