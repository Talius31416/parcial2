package org.uniquindio.edu.co.p2.parcial2prog2.app;

import org.uniquindio.edu.co.p2.parcial2prog2.model.EmpresaFacade;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        EmpresaFacade empresaFacade = new EmpresaFacade();
        Scanner scanner = new Scanner(System.in);

        boolean salir = false;
        while (!salir) {
            System.out.println("\n--------------- MENÚ PRINCIPAL GESTOR DE INMUEBLES -----------------");
            System.out.println("1. Crear Inmueble");
            System.out.println("2. Listar Inmuebles");
            System.out.println("3. Actualizar Inmueble");
            System.out.println("4. Eliminar Inmueble");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = -1;
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();

            } catch (InputMismatchException e) {
                System.out.println("Opción inválida. Por favor ingrese un número del 1 al 5.");
                scanner.nextLine();
                continue;
            }

            try {
                switch (opcion) {
                    case 1:
                        empresaFacade.crearInmueble();
                        break;
                    case 2:
                        empresaFacade.listarInmueble();
                        break;
                    case 3:
                        System.out.print("Ingrese el ID del inmueble a actualizar: ");
                        String idActualizar = scanner.nextLine();
                        empresaFacade.actualizarInmueble(idActualizar);
                        break;
                    case 4:
                        System.out.print("Ingrese el ID del inmueble a eliminar: ");
                        String idEliminar = scanner.nextLine();
                        empresaFacade.eliminarInmueble(idEliminar);
                        break;

                    case 5:
                        System.out.println("Saliendo...");
                        salir = true;
                        break;
                    default:
                        System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Ocurrió un error inesperado: " + ex.getMessage());
            }
        }
    }
}
