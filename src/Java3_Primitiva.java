import java.util.Random;
import java.util.Scanner;

public class Java3_Primitiva{

    // Funcion para imprimir la matriz y no tenre que repetirse
    public static void Imprimirarray (String arrayPrimitiva[]){
        for (int i = 0; i < arrayPrimitiva.length; i++) {
            System.out.print(arrayPrimitiva[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[]args){
        // Importo lo necesario y generlo los arrays
        Random alea = new Random();
        Scanner leer = new Scanner(System.in);
        String arrayPrimitiva[] = new String[6];

        // Relleno el arra con numeros aleaorios del 1 al 100
        for (int i = 0; i < arrayPrimitiva.length; i++) {
            int numAlea = alea.nextInt(100);
            arrayPrimitiva[i] = String.valueOf(numAlea);
        }

        Imprimirarray(arrayPrimitiva);

        // Pido al usuiario varios numeros del array para remplazarlos por XX
        System.out.print("Dame el primer numero: ");
        String cadUsuario1 = leer.next();
        for (int i = 0; i < arrayPrimitiva.length; i++) {
            if (cadUsuario1.equals(arrayPrimitiva[i])){
                arrayPrimitiva[i] = "XX";
            }
        }

        // Pido al usuiario varios numeros del array para remplazarlos por XX
        System.out.print("Dame el segundo numero: ");
        String cadUsuario2 = leer.next();
        for (int i = 0; i < arrayPrimitiva.length; i++) {
            if (cadUsuario2.equals(arrayPrimitiva[i])){
                arrayPrimitiva[i] = "XX";
            }
        }

        // Pido al usuiario varios numeros del array para remplazarlos por XX
        System.out.print("Dame el tercer numero: ");
        String cadUsuario3 = leer.next();
        for (int i = 0; i < arrayPrimitiva.length; i++) {
            if (cadUsuario3.equals(arrayPrimitiva[i])){
                arrayPrimitiva[i] = "XX";
            }
        }

        Imprimirarray(arrayPrimitiva);
    }
}