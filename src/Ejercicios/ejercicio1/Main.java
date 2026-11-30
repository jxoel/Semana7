package Ejercicios.ejercicio1;

public class Main {
    public static void main(String[] args) {
        Sprint sprint = new Sprint();
        sprint.crearTarea("T01", "Crear base de datos", 6);
        sprint.crearTarea("T02", "Pantalla de login", 4);
        sprint.crearTarea("T03", "API de usuarios", 8);
        sprint.crearTarea("T04", "Pruebas", 5);
        sprint.crearTarea("T05", "Documentacion", 3);
        System.out.println(sprint.mostrarTareas());

        System.out.println("Completar T01: " + sprint.completarTarea("T01"));
        System.out.println("Completar T03: " + sprint.completarTarea("T03"));
        System.out.println("Completar T99: " + sprint.completarTarea("T99"));

        Tarea encontrada = sprint.buscarTarea("T02");
        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.mostrarInformacion());
        }
        if (sprint.buscarTarea("T99") == null) {
            System.out.println("T99 no existe");
        }

        System.out.println("Completadas: " + sprint.contarCompletadas());
        System.out.println("Horas pendientes: " + sprint.calcularHorasPendientes());
        System.out.println(sprint.mostrarTareas());
    }
}
