/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaadopcion;


class Ave extends Mascota {

    private String tipo;

    public Ave(String nombre, int edad, String tipo) {
        super(nombre, edad);
        this.tipo = tipo;
    }

    public void mostrar() {
        super.mostrar();
        System.out.println("Tipo de ave: " + tipo);
    }
}