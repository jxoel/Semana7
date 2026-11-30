package Ejercicios.ejercicio2;

import java.util.ArrayList;

public class EmpresaSoftware {
    private ArrayList<Proyecto> proyectos;

    public EmpresaSoftware() {
        proyectos = new ArrayList<>();
    }

    public void agregarProyecto(Proyecto proyecto) {
        proyectos.add(proyecto);
    }

    public int cantidadProyectos() {
        return proyectos.size();
    }

    public Proyecto buscarProyecto(String codigo) {
        for (Proyecto p : proyectos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminarProyecto(String codigo) {
        Proyecto p = buscarProyecto(codigo);
        if (p != null) {
            proyectos.remove(p);
            return true;
        }
        return false;
    }

    public double calcularPresupuestoTotal() {
        double total = 0;
        for (Proyecto p : proyectos) {
            total += p.getPresupuesto();
        }
        return total;
    }

    public String mostrarProyectos() {
        String resultado = "";
        for (Proyecto p : proyectos) {
            resultado += p.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
