/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author Mario
 */
public class Administrador {
    private Queue<Proceso> cola_procesos = new LinkedList<>();
    
    public Administrador(){
        
    }
    
    public void agregar(Proceso p){
        p.setEstado(Estado.READY);
        cola_procesos.add(p);
        System.out.println("Proceso agregado: " + p.toString());
    }
    
    public Proceso desencolar(){
        Proceso p = cola_procesos.poll();
        if (p != null) {
            System.out.println("Desencolado " + p.toString());
        }
        return p;
    }
    
    public void planificar(){
        while(!cola_procesos.isEmpty()){
            Proceso p = cola_procesos.poll();
            p.setEstado(Estado.RUNNNING);
            System.out.println("Ejecutando " + p.toString());
            
            try {
                Thread.sleep(p.getDuracion());
            } catch (InterruptedException ex) {
                System.getLogger(Administrador.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
            
            p.setEstado(Estado.EXIT);
            System.out.println("Finalizado " + p.toString());
        }
    }
    
}
