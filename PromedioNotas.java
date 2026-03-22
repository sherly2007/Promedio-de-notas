/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author USER
 */
import java.util.Scanner;

public class PromedioNotas {

    // Función con parámetros y retorno
    public static double calcularPromedio(double n1, double n2, double n3) {
        double promedio = (n1 + n2 + n3) / 3;
        return promedio; // retorno del valor
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese la nota 1: ");
        double nota1 = sc.nextDouble();

        System.out.print("Ingrese la nota 2: ");
        double nota2 = sc.nextDouble();

        System.out.print("Ingrese la nota 3: ");
        double nota3 = sc.nextDouble();

        // Llamada a la función
        double resultado = calcularPromedio(nota1, nota2, nota3);

        // Mostrar resultado
        System.out.println("El promedio es: " + resultado);
    }
}

    