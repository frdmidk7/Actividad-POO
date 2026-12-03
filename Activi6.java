import java.util.ArrayList;
import java.util.Scanner;

enum Jornada {
    MANANA,
    TARDE,
    NOCHE
}

class Estudiante {
    String nombre;
    Jornada jornada;
}

public class Activi6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        System.out.print("¿Cuántos estudiantes vas a registrar? ");
        int cantidad = sc.nextInt();
        sc.nextLine(); // limpia el salto de línea que deja nextInt()

        for (int i = 0; i < cantidad; i++) {
            Estudiante est = new Estudiante();

            System.out.print("Nombre del estudiante " + (i + 1) + ": ");
            est.nombre = sc.nextLine();

            System.out.print("Jornada (MANANA, TARDE, NOCHE): ");
            String opcion = sc.nextLine().toUpperCase();

            if (opcion.equals("MANANA")) {
                est.jornada = Jornada.MANANA;
            } else if (opcion.equals("TARDE")) {
                est.jornada = Jornada.TARDE;
            } else if (opcion.equals("NOCHE")) {
                est.jornada = Jornada.NOCHE;
            } else {
                System.out.println("Jornada no válida, se asignará NOCHE por defecto.");
                est.jornada = Jornada.NOCHE;
            }

            estudiantes.add(est);
        }

        System.out.println("\nEstudiantes de la jornada de la TARDE:");
        for (Estudiante est : estudiantes) {
            if (est.jornada == Jornada.TARDE) {
                System.out.println("- " + est.nombre);
            }
        }

        sc.close();
    }
}