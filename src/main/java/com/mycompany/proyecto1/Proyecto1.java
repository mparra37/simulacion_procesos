/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto1;

/**
 *
 * @author Mario
 */
public class Proyecto1 {

    public static void main(String[] args) {
        Proceso p1 = new Proceso(1, "Chrome", Estado.NEW, 0, 5000);
        Proceso p2 = new Proceso(2, "Word", Estado.NEW, 0, 2000);
        Proceso p3 = new Proceso(3, "Spotify", Estado.NEW, 0, 3000);
        Proceso p4 = new Proceso(4, "Bloc", Estado.NEW, 0, 1000);
        
        Administrador admin = new Administrador();
        
        admin.agregar(p1);
        admin.agregar(p2);
        admin.agregar(p3);
        admin.agregar(p4);
        
        admin.planificar();
    }
}
