import java.util.Scanner;

public class J01_RobotAlmacen {
    public static void main(String[] args) {

        Scanner lector = new Scanner(System.in);

        int filas = lector.nextInt();
        int columnas = lector.nextInt();
        lector.nextLine();

        char[][] tablero = new char[filas][columnas];

        for (int i = 0; i < filas; i++) {
            String linea = lector.nextLine();

            for (int j = 0; j < columnas; j++) {
                tablero[i][j] = linea.charAt(j);
            }
        }

        int fila = lector.nextInt() - 1;
        int columna = lector.nextInt() - 1;
        lector.nextLine();

        String ordenes = lector.nextLine();

        int bloqueos = 0;

        for (int i = 0; i < ordenes.length(); i++) {

            int nuevaFila = fila;
            int nuevaColumna = columna;

            char orden = ordenes.charAt(i);

            if (orden == 'N') {
                nuevaFila--;
            }
            else if (orden == 'S') {
                nuevaFila++;
            }
            else if (orden == 'E') {
                nuevaColumna++;
            }
            else if (orden == 'O') {
                nuevaColumna--;
            }

            if (nuevaFila < 0 ||
                    nuevaFila >= filas ||
                    nuevaColumna < 0 ||
                    nuevaColumna >= columnas ||
                    tablero[nuevaFila][nuevaColumna] == '#') {

                bloqueos++;
            }
            else {
                fila = nuevaFila;
                columna = nuevaColumna;
            }
        }

        System.out.println((fila + 1) + " " + (columna + 1) + " " + bloqueos);
    }
}