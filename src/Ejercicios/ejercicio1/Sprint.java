package Ejercicios.ejercicio1;

import java.util.ArrayList;

public class Sprint {
    private ArrayList<Tarea> tareas;

    public Sprint() {
        tareas = new ArrayList<>();
    }

    public void crearTarea(String codigo, String titulo, double horas) {
        Tarea tarea = new Tarea(codigo, titulo, horas);
        tareas.add(tarea);
    }

    public Tarea buscarTarea(String codigo) {
        for (Tarea t : tareas) {
            if (t.getCodigo().equals(codigo)) {
                return t;
            }
        }
        return null;
    }

    public boolean completarTarea(String codigo) {
        Tarea t = buscarTarea(codigo);
        if (t != null) {
            t.completar();
            return true;
        }
        return false;
    }

    public int contarCompletadas() {
        int contador = 0;
        for (Tarea t : tareas) {
            if (t.isCompletada()) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularHorasPendientes() {
        double total = 0;
        for (Tarea t : tareas) {
            if (!t.isCompletada()) {
                total += t.getHoras();
            }
        }
        return total;
    }

    public String mostrarTareas() {
        String resultado = "";
        for (Tarea t : tareas) {
            resultado += t.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}