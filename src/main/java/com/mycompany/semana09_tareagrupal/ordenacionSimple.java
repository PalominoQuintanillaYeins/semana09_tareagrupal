package com.mycompany.semana09_tareagrupal;

import java.util.Arrays;
import java.util.Scanner;

public class ordenacionSimple {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos datos ingresará? ");
        int n = sc.nextInt();
        int[] datos = new int[n];

        System.out.println("\nIngrese los datos:");
        for (int i = 0; i < n; i++) {
            System.out.print("Dato " + (i + 1) + ": ");
            datos[i] = sc.nextInt();
        }

        System.out.println("\n--- MENÚ ---");
        System.out.println("1. Orden Ascendente");
        System.out.println("2. Orden Descendente");
        System.out.print("Opción: ");
        int op = sc.nextInt();

        if (op == 1) {
            Arrays.sort(datos);
            System.out.println("\nOrden Ascendente: " + Arrays.toString(datos));
        } else if (op == 2) {
            Arrays.sort(datos);
            System.out.println("\nOrden Descendente: " + Arrays.toString(invertir(datos)));
        } else {
            System.out.println("Opción inválida");
        }
    }

      public static int[] invertir(int[] arr) {
        int[] temp = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            temp[arr.length - 1 - i] = arr[i];
        }
        return temp;
    }
}

