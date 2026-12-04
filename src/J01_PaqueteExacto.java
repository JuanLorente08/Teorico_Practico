import java.util.Scanner;

public class J01_PaqueteExacto {
    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        int n = lector.nextInt();
        int p = lector.nextInt();

        int[] cajas = new int[n];

        for (int i = 0; i < n; i++) {
            cajas[i] = lector.nextInt();
        }

        boolean encontrado = false;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (cajas[i] + cajas[j] == p) {

                    System.out.println((i + 1) + " " + (j + 1));
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                break;
            }
        }

        if (!encontrado) {
            System.out.println("IMPOSIBLE");
        }
    }
}