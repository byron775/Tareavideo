/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1907;

import java.util.Scanner;

/**
 *
 * @author mayqm
 */
public class Ejercicio1907 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here ESTO ES ANOTACIONES
//        eJEMPLO PARA ESCRIBIR Y LEER EN JAVA
//        System.out.println("Hola buenas tardes");
//        // ESTO ES PARA ESCRIBIR
//        Scanner lectura=new Scanner (System.in);
//ESTO PARA LEER
//        lectura.nextInt();

// ++++++++++++Programa para calcular el área de un triángulo
int base, altura, area;
        System.out.println("Ingrese la base");
        Scanner lectura = new Scanner(System.in);
        base = lectura.nextInt();
        System.out.println("Ingrese la altura");
        altura = lectura.nextInt();
        area = (base * altura) / 2;
        System.out.println("El área es" + area);
        //imprimir
        //para poner System etc. sou y se presiona ctl espacio

    }
    
}
