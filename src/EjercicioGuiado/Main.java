package EjercicioGuiado;

public class Main {
    public static void main(String[] args) {
        Desarrollador d1 = new Desarrollador("D01", "Ana", "Backend", 20);
        Desarrollador d2 = new Desarrollador("D02", "Luis", "Frontend", 15);
        Desarrollador d3 = new Desarrollador("D03", "Marta", "Base de datos", 10);

        Proyecto proyecto = new Proyecto("Sistema de ventas");
        System.out.println("Desarrolladores al inicio: " + proyecto.cantidadDesarrolladores());

        proyecto.agregarDesarrollador(d1);
        proyecto.agregarDesarrollador(d2);
        proyecto.agregarDesarrollador(d3);
        System.out.println(proyecto.mostrarEquipo());

        Desarrollador encontrado = proyecto.buscarDesarrollador("D02");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        }
        if (proyecto.buscarDesarrollador("D99") == null) {
            System.out.println("D99 no existe");
        }

        System.out.println("Eliminar D01: " + proyecto.eliminarDesarrollador("D01"));
        System.out.println("Eliminar D99: " + proyecto.eliminarDesarrollador("D99"));
        System.out.println("Desarrolladores ahora: " + proyecto.cantidadDesarrolladores());
        System.out.println("Horas totales: " + proyecto.calcularTotalHoras());
        System.out.println("D01 sigue existiendo: " + d1.mostrarInformacion());
    }
}
