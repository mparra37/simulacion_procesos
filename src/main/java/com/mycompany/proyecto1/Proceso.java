/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1;

/**
 *
 * @author Mario
 */
public class Proceso {
    private int id;
    private String nombre;
    private Estado estado;
    private long duracion;
    private int prioridad; //0.- baja; 1.- media; 2.-alta
    
    public Proceso(){
        
    }

    public Proceso(int id, String nombre, Estado estado, int prioridad, long duracion) {
        this.id = id;
        this.nombre = nombre;
        this.estado = estado;
        this.prioridad = prioridad;
        this.duracion = duracion;
    }

    public long getDuracion() {
        return duracion;
    }

    public void setDuracion(long duracion) {
        this.duracion = duracion;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + this.id;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Proceso other = (Proceso) obj;
        return this.id == other.id;
    }
    
    

    @Override
    public String toString() {
        return "Proceso{" + "id=" + id + ", nombre=" + nombre + ", estado=" + estado + ", duracion=" + duracion + ", prioridad=" + prioridad + '}';
    }

   
    
    
    
    
}
