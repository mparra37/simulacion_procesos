/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 *
 * @author Mario
 */
public class pruebaPrioridad {
    
    
    public static void main(String args[]){
        
        PriorityQueue<Integer> cola_prioridad = new PriorityQueue<>();
        
        cola_prioridad.add(20);
        cola_prioridad.add(5);
        cola_prioridad.add(25);
        cola_prioridad.add(1);
        cola_prioridad.add(30);
        cola_prioridad.add(7);
        
        while(!cola_prioridad.isEmpty()){
            System.out.println(cola_prioridad.poll() + "");
        }
        
        
        PriorityQueue<MiniProceso> cola2 = new PriorityQueue<>(Comparator.comparingInt(MiniProceso::getPrioridad));
        
        cola2.add(new MiniProceso("Chrome", 2));
        cola2.add(new MiniProceso("Word", 1));
        cola2.add(new MiniProceso("Actualizar", 3));
        
        while(!cola2.isEmpty()){
            System.out.println(cola2.poll().toString());
        }
        
        
    }
}

