import java.util.Scanner;

public class J01_EsquinasEncendidas {
    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        int filas = lector.nextInt();
        int columnas = lector.nextInt();

        int[][] panel = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                panel[i][j] = lector.nextInt();
            }
        }

        int borde = 0;
        int interior = 0;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {

                if (panel[i][j] == 1) {

                    if (i == 0 || i == filas - 1 ||
                            j == 0 || j == columnas - 1) {

                        borde++;
                    } else {
                        interior++;
                    }
                }
            }
        }

        System.out.println(borde + " " + interior);
    }
}