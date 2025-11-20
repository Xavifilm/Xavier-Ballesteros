
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Repaso {
    public static void main(String[] args) {

        //suma, resta, multiplicacion, division

        //ingreso de 2 numeros
        //doblue puedes ingresar diferentestipo de numeros sean decimales o enteros
        //int ingresar numeros enteros mas no decimales
        //foat puedes ingresar numeros decimales pero nunca enteros

        //float numero_1 = 15f;
        //float numero_2 = 10f;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa numero #1: ");
        float numero_1 = scanner.nextFloat();
        System.out.println("Ingresa numero #2: ");
        float numero_2 = scanner.nextFloat();

        //suma
        float suma = numero_1 + numero_2;

        //resta
        float resta = numero_1 - numero_2;

        //multiplicacion
        float multiplicacion = numero_1 * numero_2;

        //division
        float division = numero_1 / numero_2;

        if (numero_2 !=0){
            System.out.println("division = " + division);
        } else {
            System.out.println("Error el segundo numero no puede ser 0");
        }

        System.out.println("suma = " + suma);
        System.out.println("Resta: "+ resta);
        System.out.println("Multiplicacion: "+ multiplicacion);
        System.out.println("Division: "+ division);


    }

}