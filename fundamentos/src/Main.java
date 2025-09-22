
//libreria matematica
import java.math.*;

//libreria Scanner
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //mi primer intento de programa

        int numero =3; //sentencias

        System.out.println("el mayor de numero:"+numero);

        //sumas y restas

        numero*=5;

        numero--;

        //potencias
        double potencia =Math.pow(numero,2);

        //muestra los numero o sumas etc
        System.out.println("el valor de numero ahora es:"+numero);

        System.out.println("el mayor de numero:"+potencia);


        Scanner lector= new Scanner(System.in);

        numero=lector.nextInt();
        System.out.println(lector);




    }
}