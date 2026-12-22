/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoobligatorioneytat;

import java.util.Arrays; //importa arreglos
import java.util.Scanner; //importa el Scanner

/**
 *
 * @author theColdpain
 */
public class NewClass4 { //crea una clase de tipo publica
    public static void main(String[] args) { //llama al metodo main de tipo publico
        Scanner input = new Scanner(System.in);//crea un Scanner con el nombre input (de entrada en ingles)
        System.out.println("Que desea hacer?\n 1.verificar entero\n 2.verificar decimal\n :ingrese el numero de la opcion:");//muestra en pantalla el mensaje en el que: presenta un menu de opciones de forma ordenada
            int menu = input.nextInt(); //crea una variable tipo Int y la asocia a la entrada por teclado de la proxima linea(Scanner)
                input.nextLine(); //limpia el buffer
        switch (menu) { //inicio de menu
            case 1://opcion 1 (verificar entero)
                    System.out.println("ingrese un valor numerico"); //muestra en pantalla el mensaje en el que: pide al usuario que ingrese un valor numerico
                    String intenstring = input.nextLine(); //crea una variable de tipo String(cadena de texto) y la asocia a la entrada por teclado de la proxima linea(Scanner)
                    System.out.println("El valor ingresado es un entero? "); //muestra en pantalla el mensaje en el que: pregunta indirectamente(ya que se responde automaticamente) al usuario si el valor ingresado es entero
                    boolean match = intenstring.matches("^[1-9][0-9]+$"); //busca el patron de comienzo con un numero entero entre 1 y 9 y continua-termina con uno o mas numeros entre 0 y 9 en la cadena String (para luego pasar a verificar entero)
                    if (!match) { //si el boolean es false 
                        System.out.println("El valor ingresado es decimal"); //se muestra en pantalla el mensaje de confirmacion de que el valor que se ingreso es decimal
                    } else { //de ser true el valor del boolean ejecuta las siguientes instrucciones
                      char[] arregloChar = intenstring.toCharArray(); //crea un arreglo de tipo char que es resultado de la cadena String convertida a arreglo.(separa los valores en caracteres y los almacena en el arreglo)
                    int[] arregloInt = new int[arregloChar.length]; //crea un arreglo de tipo entero con el largo igual al argo del arreglo tipo char
                        System.out.println("El valor ingresado es un entero");
                    int externa=1;int base=10;
                        for (int iterador=(arregloChar.length-1); iterador >= 0; iterador--) { //el indice iterador comienza en 0 y mientras el iterador sea menor al largo del arregloChar se aumentara en 1 el valor de iterador(indice).
                         arregloInt[iterador] = Character.getNumericValue(arregloChar[iterador]);   //ingresa en la posicion iterador(indice) de arregloInt el valor de arregloChar segun su posicion iterador.
                //       int exponente=iterador; int potencia=(int) Math.pow(base,exponente); int algoritmo=potencia*arregloInt[iterador];
// int interna=externa*iterador*10;
                       // System.out.println(potencia+"|");
                       //     System.out.println(interna+" interna");
                       
                            
                      
                        int algoritmo=externa*=base;int total=algoritmo*iterador;
                            System.out.println(total);
                        // potencia++;
                    } 
                       // if (iterador=(arregloChar.length-1)){}
                        System.out.println(Arrays.toString(arregloInt));
                break; //frena-cierra el: caso 1-opcion 1
           }
            default:
                System.out.println("Error opcion invalida | ingrese una opcion valida de numero entero que comience entre 1 y 9"); //muestra en pantalla el mensaje en el que: advierte de un error en el ingreso del numero
                ;  //(opcion por defecto(en caso de error)(y)fin del menu
        } //llave de cierre del switch(menu)

    }//llave de cierre del metodo main

}//llave de cierre de la clase

