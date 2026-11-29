/*
    String builder
        sirve para construir textos poco a poco
        (Se usa) = out.append(simbolo);
    lenght()
        La cantidad de caracteres que tiene un texto
    charAt()
        permite obtener el caracter que está aún una posición concreta
    Integer.parseInt() y String.valueOf()
        int veces = Integer.parseInt(String.valueOf(ch));
        Convierte el carácter en un texto (pero en verdad son dos conversiones)
    Continue
        Significa que si la cifra es cero, se salta el resto de esa vuelta del bucle y pasa a la siguiente.
    Break
        Significa que si la línea es "0", se termina el bucle completamente.
    equals()
        Comprueba si el contenido del texto es ...
    toString()
        Recuerda que out es un StringBuilder.
        toString() convierte su contenido en un String normal.
        Así podemos devolver el texto construido.
    potencia = n - 1 - i
        Esta es probablemente la operación más importante para entender cómo funciona el ejercicio.
    Acceder a un array mediante una variable
        char simbolo = SIMBOLO[potencia];
        Es exactamente igual que escribir: char letra = SIMBOLO[2];
*/

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Jeroglifico{
    private static final char[] SIMBOLO = {
            'T','G','C','F','D','R','H'
    };

    private static String convJeroglifico(String numero){
        StringBuilder out = new StringBuilder();
        int n = numero.length(); // 2

        for (int i = 0; i < n; i++) {
            char ch = numero.charAt(i);
            int veces = Integer.parseInt(String.valueOf(ch));

            if (veces == 0) continue;
            int potencia = n - 1 - i; // 2 - 1 - 0 = 1 (buscar cuantas veces tengo que multiplicar ese numero)
            char simbolo = SIMBOLO[potencia]; // Guardar ese valor en la matrix/char
            for (int k = 0; k < veces; k++) {
                out.append(simbolo);
            }
        }
        return out.toString();
    }

    public static void main(String[]args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String linea;

        while ((linea = br.readLine()) != null){
            linea = linea.trim();
            if (linea.isEmpty()) continue;
            if (linea.equals("0")) break;

            String res = convJeroglifico(linea);
            bw.write(res);
            bw.newLine();
        }
        bw.flush();
    }

}