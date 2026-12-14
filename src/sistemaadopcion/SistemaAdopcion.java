
package sistemaadopcion;

import java.util.Scanner;

public class SistemaAdopcion {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        Mascota mascota = null;
        Adoptante adoptante = null;
        Adopcion adopcion = null;

        int opcion = 0;

        while (opcion != 6) {

            System.out.println("\n SISTEMA DE ADOPCION");
            System.out.println("1. Registrar perro");
            System.out.println("2. Registrar gato");
            System.out.println("3. Registrar ave");
            System.out.println("4. Registrar adoptante");
            System.out.println("5. Realizar adopcion");
            System.out.println("6. Salir");
            System.out.print("Seleccione: ");

            opcion = leer.nextInt();
            leer.nextLine();

            if (opcion >= 1 && opcion <= 3) {

                System.out.print("Nombre: ");
                String nombre = leer.nextLine();

                System.out.print("Edad: ");
                int edad = leer.nextInt();
                leer.nextLine();

                if (opcion == 1) {
                    System.out.print("Raza: ");
                    String raza = leer.nextLine();
                    mascota = new Perro(nombre, edad, raza);
                } 
                else if (opcion == 2) {
                    System.out.print("Raza: ");
                    String raza = leer.nextLine();
                    mascota = new Gato(nombre, edad, raza);
                } 
                else {
                    System.out.print("Tipo de ave: ");
                    String tipo = leer.nextLine();
                    mascota = new Ave(nombre, edad, tipo);
                }

                System.out.println("Mascota registrada.");

            } 
            else if (opcion == 4) {

                System.out.print("Nombre del adoptante: ");
                String nombre = leer.nextLine();

                System.out.print("Telefono: ");
                String telefono = leer.nextLine();

                adoptante = new Adoptante(nombre, telefono);

                System.out.println("Adoptante registrado.");

            } 
            else if (opcion == 5) {

                if (mascota != null && adoptante != null) {

                    if (mascota.estado.equals("Disponible")) {
                        adopcion = new Adopcion(mascota, adoptante);
                        adopcion.realizar();
                        adopcion.mostrar();
                    } else {
                        System.out.println("Esta mascota ya fue adoptada.");
                    }

                } else {
                    System.out.println("Registre primero una mascota y un adoptante.");
                }

            } 
            else if (opcion == 6) {
                System.out.println("Programa terminado.");
            } 
            else {
                System.out.println("Opcion incorrecta.");
            }
        }

        leer.close();
    }
}

