/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaadopcion;


class Adopcion {

    private Mascota mascota;
    private Adoptante adoptante;

    public Adopcion(Mascota mascota, Adoptante adoptante) {
        this.mascota = mascota;
        this.adoptante = adoptante;
    }

    public void realizar() {
        mascota.estado = "Adoptada";
        System.out.println("Adopcion realizada correctamente.");
    }

    public void mostrar() {
        System.out.println("\n--- DATOS DE ADOPCION ---");
        mascota.mostrar();
        adoptante.mostrar();
    }
}