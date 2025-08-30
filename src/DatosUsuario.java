import java.util.Scanner;

public class DatosUsuario {
    public static void main (String [] args){
        Scanner entrada= new Scanner(System.in);
        System.out.print ("Ingresa tu nombre: ");
        String nombre= entrada.nextLine();
        System.out.print("Ingresa tu edad: ");
        String edad= entrada.nextLine();
        
        System.out.println("Datos ingresados: ");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}
