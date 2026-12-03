import java.util.ArrayList;
import java.util.Scanner;

class Estudiante {
    String nombre;
    int edad;
    double promedio;

    void saludar() {
        System.out.println("Hola, soy " + nombre);
    }
}

class Curso {
    String nombre;
    ArrayList<Estudiante> estudiantes = new ArrayList<>();

    void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    void mostrarEstudiantes() {
        System.out.println("Curso: " + nombre);
        System.out.println("Estudiantes registrados:");
        for (Estudiante e : estudiantes) {
            System.out.println("- " + e.nombre);
        }
    }
}

public class Activi5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Curso curso = new Curso();

        System.out.print("Escribe el nombre del curso: ");
        curso.nombre = sc.nextLine();

        for (int i = 0; i < 3; i++) {
            Estudiante est = new Estudiante();
            System.out.print("Escribe el nombre del estudiante " + (i + 1) + ": ");
            est.nombre = sc.nextLine();
            curso.agregarEstudiante(est);
        }

        System.out.println();
        curso.mostrarEstudiantes();

        sc.close();
    }
}