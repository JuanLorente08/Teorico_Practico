import java.util.Scanner;

public class J01_RachaLecturas {
    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        int n = lector.nextInt();

        int[] numeros = new int[n];

        for (int i = 0; i < n; i++) {
            numeros[i] = lector.nextInt();
        }

        int mejorLongitud = 1;
        int mejorPosicion = 1;
        int mejorValor = numeros[0];

        int longitudActual = 1;
        int posicionActual = 1;

        for (int i = 1; i < n; i++) {

            if (numeros[i] == numeros[i - 1]) {
                longitudActual++;
            } else {
                longitudActual = 1;
                posicionActual = i + 1;
            }

            if (longitudActual > mejorLongitud) {
                mejorLongitud = longitudActual;
                mejorPosicion = posicionActual;
                mejorValor = numeros[i];
            }
        }

        System.out.println(mejorLongitud + " " + mejorPosicion + " " + mejorValor);
    }
}