/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Alumno
 */
import java.util.Scanner;
public class ejercicio6 {
public static void main(String[] args){
    float prec;
    float iva;
    float tot;
    Scanner piker = new Scanner (System.in) ;
    System.out.println("ingrese un precio por teclado:") ; 
      prec = piker.nextInt();
      iva=prec/22;  
      tot = prec + iva;
      System.out.println("su precio + iva es : "+tot) ;   
}
}