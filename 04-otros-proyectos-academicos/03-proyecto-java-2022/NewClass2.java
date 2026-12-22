/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoobligatorioneytat;
import java.util.Scanner;
/**
 *
 * @author theColdpain
 */
public class NewClass2 {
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
                    boolean match = var1.matches("^[1-9][0-9]+\\.[0-9]+"); //busca el patron para luego verificar entero
                    char[] numerosChar = var1.toCharArray();
                    if (match) {
                        System.out.println("no, El valor ingresado es decimal");
                    } else {
                        System.out.println("si, El valor ingresado es un entero");
                    
                        for (int largo = 0;largo < numerosChar.length; largo++) {
                    int a,b,c,d,e,f,g,h,i,j;
                    a = Character.getNumericValue((var1.charAt(largo - 0)));
                    b = Character.getNumericValue((var1.charAt(largo - 1)));
                    c = Character.getNumericValue((var1.charAt(largo - 2)));
                    d = Character.getNumericValue((var1.charAt(largo - 3)));
                    e = Character.getNumericValue((var1.charAt(largo - 4)));
                    f = Character.getNumericValue((var1.charAt(largo - 5)));
                    g = Character.getNumericValue((var1.charAt(largo - 6)));
                    h = Character.getNumericValue((var1.charAt(largo - 7)));
                    i = Character.getNumericValue((var1.charAt(largo - 8)));
                    j = Character.getNumericValue((var1.charAt(largo - 9)));
                    
                     int total2 = (a * 1) + (b * 10); 
                     int total3 = (a * 1) + (b * 10) + (c * 100);
                     int total4 = (a * 1) + (b * 10) + (c * 100) + (d*1000);
                     int total5 = (a * 1) + (b * 10) + (c * 100) + (d*1000)+ (e*10000);
                     int total6 = (a * 1) + (b * 10) + (c * 100) + (d*1000)+ (e*10000)+ (f*100000);
                     int total7 = (a * 1) + (b * 10) + (c * 100) + (d*1000)+ (e*10000)+ (f*100000)+ (g*1000000);
                     int total8 = (a * 1) + (b * 10) + (c * 100) + (d*1000)+ (e*10000)+ (f*100000)+ (g*1000000)+ (h*10000000);
                     int total9 = (a * 1) + (b * 10) + (c * 100) + (d*1000)+ (e*10000)+ (f*100000)+ (g*1000000)+ (h*10000000)+ (i*100000000);
                     int total10 = (a * 1) + (b * 10) + (c * 100) + (d*1000)+ (e*10000)+ (f*100000)+ (g*1000000)+ (h*10000000)+ (i*100000000)+ (j*1000000000);
                    
                   if (largo==-1)                                         
                   System.out.println("El String convertido es:"+a*1);      
                   else if (largo==1)
                           System.out.println("El String convertido es:"+total2);
                       if  (largo==2)
                         System.out.println("El String convertido es:"+total3);
                       if (largo==3)  
                         System.out.println("El String convertido es:"+total4); 
                       if (largo==4)     
                         System.out.println("El String convertido es:"+total5);
                       if (largo==5)
                         System.out.println("El String convertido es:"+total6);
                       if (largo==6)
                         System.out.println("El String convertido es:"+total7);
                       if (largo==7)
                         System.out.println("El String convertido es:"+total8);
                       if (largo==8)
                         System.out.println("El String convertido es:"+total9);
                       if (largo==9)
                        
                         System.out.println("El String convertido es:"+total10);
                    System.out.println("Error este valor no es un numero entero");
                }
                break;
           }
            default:
                System.out.println("Error opcion invalida | ingrese una opcion valida en numeros del 1(enteros) al 2(Decimales)");
                ;  //(opcion por defecto(en caso de error)(y)yhfin del menu
                input1.nextLine();
                
        }

    }

}


