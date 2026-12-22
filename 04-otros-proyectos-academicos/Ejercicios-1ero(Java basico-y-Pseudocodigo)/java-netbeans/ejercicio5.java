/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.Scanner;
/**
 *
 * @author Alumno
 */
public class ejercicio5 {
    public static void main(String[] args){
    int a,b;
    Scanner piker = new Scanner (System.in) ;
    System.out.println("ingrese un valor por teclado:") ;
    a = piker.nextInt();
    System.out.println("ingrese otro valor por teclado:") ;
    b = piker.nextInt();
    if (a>b){
  System.out.println("el valor mayor es "+a) ;
    } else {
    System.out.println("el valor mayor es "+b) ;
    }}
}