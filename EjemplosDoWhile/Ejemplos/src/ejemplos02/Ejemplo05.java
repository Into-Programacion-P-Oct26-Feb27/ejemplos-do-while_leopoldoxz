/*
 Este programa genera el resultado de
 4 elevado a la potencia 3
 Donde número = 4 y potencia = 3

 Agregar los cambios necesarios para que tanto número y potencia 
 sean ingresados por teclado por el usuario.
 */
package ejemplos02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo05 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        // 2. numero, i[0, n]
        double numero;
        // 3. potencia, i[0, n]
        double potencia;
        // 6. resultado, i[0, n]
        double resultado;
        int contador = 1;
        // numero <-- 4
        System.out.println("Ingrese numero");
            numero= entrada.nextDouble();
            
        System.out.println("Ingrese la potencia ");
            potencia= entrada.nextDouble();
                    
        // 8. potencia <-- 3
     
        // 9. resultado <-- 1
        resultado = 1;

      

        do {
            resultado = resultado * numero;
            contador = contador + 1;
        } while (contador <= potencia);

         System.out.printf("%.2f\n", resultado);
    }
}
