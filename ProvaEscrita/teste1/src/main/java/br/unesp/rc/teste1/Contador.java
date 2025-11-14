/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.teste1;

/**
 *
 * @author muril
 */
public class Contador {
    private static int contador = 0;

    public Contador() {
        contador++;
    }

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Contador.contador = contador;
    }
    
    

    @Override
    public String toString() {
        return "Contador{" + "contador=" + contador + '}';
    }
    
    
}
