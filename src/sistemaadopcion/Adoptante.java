/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaadopcion;


class Adoptante {

    private String nombre;
    private String telefono;

    public Adoptante(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public void mostrar() {
        System.out.println("Adoptante: " + nombre);
        System.out.println("Telefono: " + telefono);
    }
}