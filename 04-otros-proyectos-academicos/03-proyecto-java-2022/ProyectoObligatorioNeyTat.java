package com.mycompany.proyectoobligatorioneytat;
import java .util.Scanner;
/**
 * @author theColdpain
 */
public class ProyectoObligatorioNeyTat {

    public static void main(String[] args) {
      Scanner input1 = new Scanner(System.in);
        System.out.println("Que desea hacer?\n 1.verificar entero\n 2.verificar decimal\n :ingrese el numero de la opcion:");
        int menu = input1.nextInt();

        input1.nextLine();
        switch (menu) { //inicio de menu
            case 1:
              //opcion 1 (verificar entero)
                    System.out.println("ingrese un valor");
                    String var1 = input1.nextLine();

                    System.out.println("El valor ingresado es un entero? ");
                     boolean match = var1.matches("^[1-9][0-9]+?\\.[0-9]+"); //busca el patron para luego verificar entero
                       char[] numerosChar = var1.toCharArray();
                         if (!match) 
                          for (int i = 0; i < numerosChar.length; i++) {                  
                        int a = Character.getNumericValue((var1.charAt(i = 0)));
                        System.out.println("El elemento " + i + " es " + numerosChar[i]);  
                        int b = Character.getNumericValue((var1.charAt(i = 1)));
                        System.out.println("El elemento " + i + " es " + numerosChar[i]);  
                        int c = Character.getNumericValue((var1.charAt(i = 2)));
                        System.out.println("El elemento " + i + " es " + numerosChar[i]);    
                        int total = (c * 1) + (b * 10) + (a * 100);
                        System.out.println(" El String Convertido a Int es: " + total);  } 
                         
                         else {
                        System.out.println("El valor ingresado no es un entero");
                    } //System.out.println("el valor verificado es " + var1); //cambiar var1(string) al int que se va a crear para guardar el valor final
                
                break;
            case 2:
                try {  //opcion 2 (verificar decimal)
                    System.out.println("ingrese un valor");
               //     String var1 = input1.nextLine();

             //       System.out.println("el valor String es " + var1);
             //       var1.matches("^[1-9][0-9]+\\.[0-9]+");    //busca el patron para luego verificar decimal 
             //       System.out.println("el valor decimal verificado es " + var1);//cambiar var1(string) al int que se va a crear para guardar el valor final
                } catch (Exception e) {
                    System.out.println("Error este valor no es un numero decimal");
                }
                break;
            default:
              System.out.println("Error opcion invalida | ingrese una opcion valida en numeros del 1 al"); //(opcion por defecto(en caso de error)(y)yhfin del menu
                 
        }}}