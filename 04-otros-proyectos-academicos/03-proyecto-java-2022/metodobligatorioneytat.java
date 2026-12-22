/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoobligatorioneytat;
import com.mycompany.proyectoobligatorioneytat.ProyectoObligatorioNeyTat;
import java.util.Scanner;

/**
 *
 * @author theColdpain
 */
public class metodobligatorioneytat {
     public static String escaner() {
        Scanner input1 = new Scanner (System.in);
        boolean flag=false;
        try {
        System.out.println("ingrese un valor");
            String entrada=input1.nextLine();          
                            }catch (Exception e){
          System.out.println("Error este valor no es numerico");
              input1.nextLine();}
            return escaner();
            
     }
}

     