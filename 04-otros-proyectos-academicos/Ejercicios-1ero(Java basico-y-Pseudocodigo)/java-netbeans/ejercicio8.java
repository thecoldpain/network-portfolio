
import java.util.Scanner;

public class ejercicio8 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String nom, sex;
        int edad;
        System.out.println("ingrese su sexo");
        sex = scan.nextLine();
        System.out.println("ingrese su nombre");
        nom = scan.nextLine(); 
        System.out.println("ingrese su edad");
        edad = scan.nextInt();

     
        if (edad >= 18 && sex.equals("masculino")) {
            System.out.println("debe realizar servicio militar");
        }
        else if(edad >= 18 && sex.equals("femenino") ){
            System.out.println("no debe realizar servicio militar");
        }
               if (edad <18 && sex.equals("masculino")) {
                System.out.println("no debe realizar servicio militar");
            }
         else if(edad <18 && sex.equals("femenino")) {
                System.out.println("no debe realizar servicio militar");
            }
            

        }
    }

