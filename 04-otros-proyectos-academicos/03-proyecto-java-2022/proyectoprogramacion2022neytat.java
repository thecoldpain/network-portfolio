/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoobligatorioneytat;

import java.util.Scanner;

/**
 *
 * @author theColdpain-ney_suarez&tatiana
 */
public class proyectoprogramacion2022neytat{

    public static void main(String[] args) {
        Scanner input1 = new Scanner(System.in);
        System.out.println("ingrese el valor a verificar y convertir");
        String var1 = input1.nextLine();
        System.out.println("el valor ingresado es entero?");
        boolean match = var1.matches("^[1-9][0-9]+\\.[0-9]+"); // crea variable booleana  y  busca el patron asignado en la variable (para verificar entero)
        char[] numerosChar = var1.toCharArray(); //Convierte una cadena en un array de caracteres
        int largo = numerosChar.length; //asigna a la variable largo el valor de largo de numerosChar
        if (match) { //si el patron coincide procede a ejecutar las siguientes instrucciones
            System.out.println("no, El valor ingresado es decimal");
            System.out.println("que deseas hacer?\n 1.convertir numero decimal\n 2.reintentar");
            int submenu=input1.nextInt();
              switch (submenu) {
                  case 1:
                      break;
                  case 2:
                      break;
              }
        } else { // en caso de no coincidir el patron en la cadena ejecuta las siguientes instrucciones
            System.out.println("si, El valor ingresado es un entero");//confirma que el valor ingresado es un entero.
            for (int iterador = 0; iterador < numerosChar.length; largo++) {  //recorre la variable y mientras el iterador sea menor a el largo del array numerosChar se le incrementara en 1 el valor.
                switch (largo) {  //estructura de control creada para manejar el valor que tendra el largo y como reaccionara el programa segun el valor de largo de la cadena.
  /*se abre el caso 1*/case 1: //en caso de ser 1 el largo se tomara el valor del iterador en la posicion 0 y la convertira en entero.
                        int var1c1 = Character.getNumericValue((var1.charAt(iterador = 0))); //toma el valor numerico posicionado en el lugar 0 del iterador el cual sera el primero lugar del largo.(hay varias variables en caso y por posicion)
                        System.out.println("El String convertido es:" + var1c1);//(al ser un valor solo no es necesario de un valor total que sume la multiplicacion de cada valor por su posicion)
                        break; // cierra el primer caso y por tanto sus instrucciones (esto se repite en los casos siguientes)
         /*""""2*/    case 2: //iguala la accion de el caso anterior pero agregando un valor mas al largo //esto mismo va para los siguientes casos.
                        int var1c2 = Character.getNumericValue((var1.charAt(iterador = 0)));
                        int var2c2 = Character.getNumericValue((var1.charAt(iterador = 1)));
                        int total2 = (var2c2 * 1) + (var1c2 * 10); // crea una variable nueva que almacenara el valor total del conjunto de valores descompuestos anteriormente.
                        System.out.println("El String convertido es:" + total2);//muestra el valor total entero.
                        break;
     /*""""3*/        case 3:
                        int var1c3 = Character.getNumericValue((var1.charAt(iterador = 0)));
                        int var2c3 = Character.getNumericValue((var1.charAt(iterador = 1)));
                        int var3c3 = Character.getNumericValue((var1.charAt(iterador = 2)));
                        int total3 = (var3c3 * 1) + (var2c3 * 10) + (var1c3 * 100);
                        System.out.println("El String convertido es:" + total3);
                        break;
      /*""""4*/      case 4:
                        int var1c4 = Character.getNumericValue((var1.charAt(iterador = 0)));
                        int var2c4 = Character.getNumericValue((var1.charAt(iterador = 1)));
                        int var3c4 = Character.getNumericValue((var1.charAt(iterador = 2)));
                        int var4c4 = Character.getNumericValue((var1.charAt(iterador = 3)));
                        int total4 = (var4c4 * 1) + (var3c4 * 10) + (var2c4 * 100) + (var1c4 * 1000);
                        System.out.println("El String convertido es:" + total4);
                        break;
     /*""""5*/      case 5:
                        int var1c5 = Character.getNumericValue((var1.charAt(iterador = 0)));
                        int var2c5 = Character.getNumericValue((var1.charAt(iterador = 1)));
                        int var3c5 = Character.getNumericValue((var1.charAt(iterador = 2)));
                        int var4c5 = Character.getNumericValue((var1.charAt(iterador = 3)));
                        int var5c5 = Character.getNumericValue((var1.charAt(iterador = 4)));
                        int total5 = (var5c5 * 1) + (var4c5 * 10) + (var3c5 * 100) + (var2c5 * 1000) + (var1c5 * 10000);
                        System.out.println("El String convertido es:" + total5);
                        break;
    /*""""6*/       case 6:
                        int var1c6 = Character.getNumericValue((var1.charAt(iterador = 0)));
                        int var2c6 = Character.getNumericValue((var1.charAt(iterador = 1)));
                        int var3c6 = Character.getNumericValue((var1.charAt(iterador = 2)));
                        int var4c6 = Character.getNumericValue((var1.charAt(iterador = 3)));
                        int var5c6 = Character.getNumericValue((var1.charAt(iterador = 4)));
                        int var6c6 = Character.getNumericValue((var1.charAt(iterador = 5)));
                        int total6 = (var6c6 * 1) + (var5c6 * 10) + (var4c6 * 100) + (var3c6 * 1000) + (var2c6 * 10000) + (var1c6 * 100000);
                        System.out.println("El String convertido es:" + total6);
                        break;
    /*""""7*/     case 7:
                        int var1c7 = Character.getNumericValue((var1.charAt(iterador = 0)));
                        int var2c7 = Character.getNumericValue((var1.charAt(iterador = 1)));
                        int var3c7 = Character.getNumericValue((var1.charAt(iterador = 2)));
                        int var4c7 = Character.getNumericValue((var1.charAt(iterador = 3)));
                        int var5c7 = Character.getNumericValue((var1.charAt(iterador = 4)));
                        int var6c7 = Character.getNumericValue((var1.charAt(iterador = 5)));
                        int var7c7 = Character.getNumericValue((var1.charAt(iterador = 6)));
                        int total7 = (var7c7 * 1) + (var6c7 * 10) + (var5c7 * 100) + (var4c7 * 1000) + (var3c7 * 10000) + (var2c7 * 100000) + (var1c7 * 1000000);
                        System.out.println("El String convertido es:" + total7);
                        break;
    /*""""8*/    case 8:
                        int var1c8 = Character.getNumericValue((var1.charAt(iterador = 0)));
                        int var2c8 = Character.getNumericValue((var1.charAt(iterador = 1)));
                        int var3c8 = Character.getNumericValue((var1.charAt(iterador = 2)));
                        int var4c8 = Character.getNumericValue((var1.charAt(iterador = 3)));
                        int var5c8 = Character.getNumericValue((var1.charAt(iterador = 4)));
                        int var6c8 = Character.getNumericValue((var1.charAt(iterador = 5)));
                        int var7c8 = Character.getNumericValue((var1.charAt(iterador = 6)));
                        int var8c8 = Character.getNumericValue((var1.charAt(iterador = 7)));
                        int total8 = (var8c8 * 1) + (var7c8 * 10) + (var6c8 * 100) + (var5c8 * 1000) + (var4c8 * 10000) + (var3c8 * 100000) + (var2c8 * 1000000) + (var1c8 * 10000000);
                        System.out.println("El String convertido es:" + total8);
                        break;
    /*""""9*/  case 9:
                        int var1c9 = Character.getNumericValue((var1.charAt(iterador = 0)));
                        int var2c9 = Character.getNumericValue((var1.charAt(iterador = 1)));
                        int var3c9 = Character.getNumericValue((var1.charAt(iterador = 2)));
                        int var4c9 = Character.getNumericValue((var1.charAt(iterador = 3)));
                        int var5c9 = Character.getNumericValue((var1.charAt(iterador = 4)));
                        int var6c9 = Character.getNumericValue((var1.charAt(iterador = 5)));
                        int var7c9 = Character.getNumericValue((var1.charAt(iterador = 6)));
                        int var8c9 = Character.getNumericValue((var1.charAt(iterador = 7)));
                        int var9c9 = Character.getNumericValue((var1.charAt(iterador = 8)));
                        int total9 = (var9c9 * 1) + (var8c9 * 10) + (var7c9 * 100) + (var6c9 * 1000) + (var5c9 * 10000) + (var4c9 * 100000) + (var3c9 * 1000000) + (var2c9 * 10000000) + (var1c9 * 100000000);
                        System.out.println("El String convertido es:" + total9);
                        break;
  /*opcion por defecto(error)*/ default:  //en caso de que haya una letra de por medio o la cantidad de numeros supere al largo admitido se imprime en pantalla en siguiente mensaje de error.
                        System.out.println("Error este valor supera la cantidad de cifras admitidas(9) o no es un numero correcto");    
                        System.out.println("intente nuevamente:");
                        input1.nextLine();   //le da la oportunidad de volver a ingresar un valor al limpiar el buffer
                        break; }
                        
                        
               
            }//llave de cierre del for
        }//llave de cierre del else (para el caso de que el numero ingresado sea entero)
    }//llave de cierre del metodo main
}//llave de cierre de la clase
