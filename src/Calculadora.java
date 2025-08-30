import java.util.Scanner;
public class Calculadora {
    public static void main (String[] args){
    Scanner entrada= new Scanner(System.in);
    
    System.out.print("Ingresa en primer numero: ");
    int numero1= entrada.nextInt();
    
    System.out.print("Ingresa en segundo numero: ");
    int numero2= entrada.nextInt();
    
    int suma= numero1 + numero2;
    int resta= numero1 - numero2;
    int multiplicacion= numero1 * numero2;
    
    System.out.println("Resultados: ");
    System.out.println("Suma: " + suma);
    System.out.println("Resta: " +  resta);
    System.out.println("Multiplicacion: " + multiplicacion);
    
    if (numero2 != 0)  {
        int division= numero1/numero2;
        System.out.println("Division: " + division);
    }
    else{
        System.out.print("Division: No se puede dividir por cero");
    }
    }
}
