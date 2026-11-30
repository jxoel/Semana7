package Ejercicios.ejercicio2;

public class Main {
    public static void main(String[] args) {
        Proyecto p1 = new Proyecto("PR01", "Tienda en linea", 15000);
        Proyecto p2 = new Proyecto("PR02", "App movil", 22000);
        Proyecto p3 = new Proyecto("PR03", "Sistema contable", 18000);
        Proyecto p4 = new Proyecto("PR04", "Portal de empleo", 9000);

        EmpresaSoftware empresa = new EmpresaSoftware();
        empresa.agregarProyecto(p1);
        empresa.agregarProyecto(p2);
        empresa.agregarProyecto(p3);
        empresa.agregarProyecto(p4);
        System.out.println(empresa.mostrarProyectos());

        Proyecto encontrado = empresa.buscarProyecto("PR02");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        }
        if (empresa.buscarProyecto("PR99") == null) {
            System.out.println("PR99 no existe");
        }

        System.out.println("Presupuesto total: " + empresa.calcularPresupuestoTotal());
        System.out.println("Eliminar PR03: " + empresa.eliminarProyecto("PR03"));
        System.out.println("Eliminar PR99: " + empresa.eliminarProyecto("PR99"));
        System.out.println("Presupuesto total: " + empresa.calcularPresupuestoTotal());
        System.out.println("PR03 sigue existiendo: " + p3.mostrarInformacion());
    }
}
