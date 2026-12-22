package unaaplicacioncualquiera;

import java.util.Scanner;  // importo el scanner

public class ejercicio3 {  
    public static void main(String[] args) { 

        int var; // declare var como entero
        Scanner leer = new Scanner(System.in); //constructor del scanner
        System.out.println("ingrese un numero entero..");
    var = leer.nextInt(); //llama al scanner y define la variable var como la entrada por teclado
        System.out.println(var+" al cuadrado es: "+ var*var); // muestra por pantalla el valor de var y luego el resultado de var al cuadrado
     
    }
}