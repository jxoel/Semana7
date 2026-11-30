package Ejercicios.ejercicio3;

import java.util.ArrayList;

public class Repositorio {
    private ArrayList<Commit> commits;

    public Repositorio() {
        commits = new ArrayList<>();
    }

    public void registrarCommit(String codigo, String autor, String descripcion) {
        Commit commit = new Commit(codigo, autor, descripcion);
        commits.add(commit);
    }

    public int cantidadCommits() {
        return commits.size();
    }

    public Commit buscarPorCodigo(String codigo) {
        for (Commit c : commits) {
            if (c.getCodigo().equals(codigo)) {
                return c;
            }
        }
        return null;
    }

    public int contarPorAutor(String autor) {
        int contador = 0;
        for (Commit c : commits) {
            if (c.getAutor().equals(autor)) {
                contador++;
            }
        }
        return contador;
    }

    public boolean eliminarUltimoCommit() {
        if (commits.size() == 0) {
            return false;
        }
        commits.remove(commits.size() - 1);
        return true;
    }

    public String mostrarHistorial() {
        String resultado = "";
        for (Commit c : commits) {
            resultado += c.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}
