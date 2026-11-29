import java.io.BufferedReader; // Lee información
import java.io.BufferedWriter; // Escribe información
import java.io.InputStreamReader; // Convierte la entrada de datos en caracteres
import java.io.OutputStreamWriter; // Convertir caracteres para convertirlos en salida

import static java.io.FileDescriptor.out;

public class Jeroglifico {
    // Genera un char (donde estan los valores)
    private static final char[] SIMBOLO = {
            'T', 'G', 'C', 'F', 'D', 'R', 'H'
    };

    public static void main(String[] args) throws Exception{
        // Importa el buffer writer y el reader
        // Buffer writter es para escribir algo (Equivalente a un sout)
        // Buffer Reader es para escribir o dar valores al programa (equivalente a un scanner)
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in ));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        String linea;

        while((linea = br.readLine()) != null){
            linea = linea.trim();
            if(linea.isEmpty()) continue;
            if(linea.equals("0"))break;

            String res = convJeroglifico(linea);
            bw.write(res);
            bw.newLine();
        }
        bw.flush();

    }
    private static String convJeroglifico(String numero){
        StringBuilder out = new StringBuilder();
        int n = numero.length();

        for (int i = 0; i < n; i++) {
            char ch = numero.charAt(i);
            int veces = Integer.parseInt(String.valueOf(ch));

            if (veces ==0) continue;
            int potencia = n - 1 -i;
            char simbolo = SIMBOLO[potencia];
            for (int k = 0; k < veces; k++) {
                out.append(simbolo);
            }
        }
        return out.toString();
    }
}
