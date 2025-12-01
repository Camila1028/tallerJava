/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tallercorte3;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author yg441
 */
public class Tallercorte3 {
    static String name;
    static double nota1, nota2, nota3, df;
    static ArrayList <String>historial = new ArrayList<>();
    
    
    public static void dEntrada(){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese su nombre: ");
        name = sc.nextLine();
        System.out.print("Ingrese su primera nota (0 a 100): ");
        nota1 = sc.nextDouble();
        System.out.print("Ingrese su segunda nota (0 a 100): ");
        nota2 = sc.nextDouble();
        System.out.print("Ingrese su tercera nota (0 a 100): ");
        nota3 = sc.nextDouble();
    }
    
    public static double calcularNota() {
        Scanner sc = new Scanner(System.in);
        double pN = nota1 * 0.3;
        double sN = nota2 * 0.3;
        double tN = nota3 * 0.4;
        df = pN + sN + tN;
        return df;
    }
    
    public static void resultado(){
        System.out.println("\nDatos del estudiante y nota definitiva: \n");
        System.out.println("Nombre del estudiante: " + name);
        System.out.println("Nota definitiva: " + df);
        String m;
        if (df > 60){
            m = "Aprobo la materia";
        }else if(df < 60 && df >= 40){
            m = "Habilita la materia";
        }else{
            m = "Reprobo la materia";}
        System.out.println(m);
        historial.add(name + " - " + df + " - " + m);

    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String continuar;
        try{
            do{
            System.out.println("\nBuen dia. Para saber su definitiva en la nota de algoritmia, ingrese los siguientes datos: \n ");
            dEntrada();
            System.out.println("\nCargando sus datos \nEspere un momento por favor...");
            Thread.sleep(1600);
            double definitiva = calcularNota();
            resultado();
            System.out.print("\nDesea ingresar otro estudiante?: ");
            continuar = sc.next();
            }while(continuar.equalsIgnoreCase("si"));}catch(InterruptedException e){
                System.out.println("Ocurrio un error en la espera");
            }
        
        System.out.print("\nDesea ver el historial de estudiantes? (si/no): ");
        String h = sc.next();
        if (h.equalsIgnoreCase("si")) {
            System.out.println("\n-----Historial-----");
            for (int i = 0; i < historial.size(); i++){
                System.out.println(historial.get(i));
    }
     }else{
         System.out.print("Que pase buen dia. Finalizando programa");}
    
}

    
}
