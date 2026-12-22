/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication40;
import java.util.Scanner;
/**
 *
 * @author Alumno
 */
public class ejercicio7 {
    public static void main(String[] args){
    Scanner sca  = new Scanner(System.in);
    
    int a,b;
      System.out.println("ingrese un valor ");
    a = sca.nextInt();  
    if (a%2==0){
            System.out.println(+a+" es par");
    }
            else {
            System.out.println(+a+" es impar");
    }    
    }
    }
