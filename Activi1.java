import java.util.Scanner;

public class Activi1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Integer[] notas = new Integer[5];

        int contador = 0;
        while (contador < notas.length) {
            System.out.print("Nota #" + (contador + 1) + ": ");
            notas[contador] = sc.nextInt();
            contador++;
        }

        Integer notaMaxima = notas[0];
        for (Integer n : notas) {
            if (n > notaMaxima) {
                notaMaxima = n;
            }
        }

        System.out.println("La nota más alta registrada es: " + notaMaxima);
        sc.close();
    }
}