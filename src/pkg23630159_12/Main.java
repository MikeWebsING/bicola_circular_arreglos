/*
 * Proyecto: Implementación de Bicola Circular (Deque) con Arreglos
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que demuestra la implementación de una Bicola Circular utilizando un arreglo estático, permitiendo inserciones por ambos extremos y eliminación por el frente.
 */
package pkg23630159_12;

import java.util.*;

public class Main {

    static Scanner l = new Scanner(System.in);
    static Scanner s = new Scanner(System.in);
    static Herramienta[] Cola = new Herramienta[5];

    static int FrenteCola = 0;
    static int FinalCola = 0;
    static int Tmax = 5,Contador=0;

    public static void Inicializa_Cola() {
        for (int i = 0; i < Tmax; i++) {
            Cola[i] = new Herramienta();
        }
        ConsultaElementosDeCola();
    }

    public static boolean ColaVacia() {
        return FinalCola == FrenteCola;

    }

    public static boolean ColaLlena() {
        return Contador == Tmax;
    }

   

     public static void EncolarFinal(Herramienta x) {
        if (ColaLlena()) {
            System.out.println("La cola está llena.");
            return;
        }
        Cola[FinalCola] = x;
        FinalCola = (FinalCola + 1) % Tmax;
        Contador++;
        System.out.println(Contador);
    }

   public static void EncolarFrente(Herramienta x) {
        if (ColaLlena()) {
            System.out.println("La cola está llena.");
            return;
        }
        FrenteCola = (FrenteCola - 1 + Tmax) % Tmax;
        Cola[FrenteCola] = x;
        Contador++;
        System.out.println(Contador);
    }

   

    public static void ConsultaElementosDeCola() {
        if (ColaVacia()) {
            System.out.println("Cola Vacia");
        } else {
            System.out.println("codigo \tNombre \tExistencia \tPrecio \tEspec");
            for (int i = 0; i < Contador; i++) {
                int Pos = (FrenteCola + i) % Tmax;
                System.out.print(Cola[Pos].getCodigo() + "\t");
                System.out.print(Cola[Pos].getNombre() + "\t");
                System.out.print(Cola[Pos].getExistencia() + "\t");
                System.out.print(Cola[Pos].getPrecio() + "\t");
                System.out.println(Cola[Pos].getEspecificacion() + "\t");
            }
        }
    }

    public static void Desencolar() {
        if (ColaVacia()) {
            System.out.println("Cola Vacia");
        } else {
            System.out.println("Elemento desencolado:");
            System.out.print(Cola[FrenteCola].getCodigo() + "\t");
            System.out.print(Cola[FrenteCola].getNombre() + "\t");
            System.out.print(Cola[FrenteCola].getExistencia() + "\t");
            System.out.print(Cola[FrenteCola].getPrecio() + "\t");
            System.out.println(Cola[FrenteCola].getEspecificacion() + "\t");
            FrenteCola = (FrenteCola + 1) % Tmax;
            Contador--;
            
        }
    }
    public static void main(String[] args) {
        Inicializa_Cola();
        int op = 0;
        while (op != 5) {
            System.out.println(" **** M  E  N  U ****  ");
            System.out.println("1. Encolar por el frente");
            System.out.println("2. Encolar por final ");
            System.out.println("3. Desencolar");
            System.out.println("4. Consultar elementos de cola");
            System.out.println("5. Terminar");
            op = l.nextInt();
            switch (op) {
                case 1:             
                        System.out.println("Encolar por frente ");
                        Herramienta x = new Herramienta();
                        System.out.println("Codigo");
                        x.setCodigo(l.nextInt());
                        System.out.println("Nombre");
                        x.setNombre(s.nextLine());
                        System.out.println("Cantidad");
                        x.setExistencia(l.nextInt());
                        System.out.println("Precio");
                        x.setPrecio(l.nextFloat());
                        System.out.println("Especificacion");
                        x.setEspecificacion(s.nextLine());
                        EncolarFrente(x);
                    

                    break;
                case 2:                  
                       System.out.println("Encolar por final ");
                        Herramienta y = new Herramienta();
                        System.out.println("Codigo");
                        y.setCodigo(l.nextInt());
                        System.out.println("Nombre");
                        y.setNombre(s.nextLine());
                        System.out.println("Cantidad");
                        y.setExistencia(l.nextInt());
                        System.out.println("Precio");
                        y.setPrecio(l.nextFloat());
                        System.out.println("Especificacion");
                        y.setEspecificacion(s.nextLine());
                        EncolarFinal(y);                    
                    break;
                case 3:
                    System.out.println("Desencolar");
                    Desencolar();
                    break;
                case 4:
                    System.out.println("Consultar elementos de cola");
                    ConsultaElementosDeCola();
                    break;
                case 5:
                    System.out.println("Terminar");
            }
        }
    }
    }






