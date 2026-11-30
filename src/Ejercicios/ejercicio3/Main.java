package Ejercicios.ejercicio3;

public class Main {
    public static void main(String[] args) {
        Repositorio repo = new Repositorio();
        repo.registrarCommit("C01", "Ana", "Estructura inicial");
        repo.registrarCommit("C02", "Luis", "Agrega login");
        repo.registrarCommit("C03", "Ana", "Corrige error de validacion");
        repo.registrarCommit("C04", "Marta", "Agrega reportes");
        repo.registrarCommit("C05", "Ana", "Mejora estilos");
        repo.registrarCommit("C06", "Luis", "Actualiza documentacion");
        System.out.println(repo.mostrarHistorial());

        Commit encontrado = repo.buscarPorCodigo("C04");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        }
        if (repo.buscarPorCodigo("C99") == null) {
            System.out.println("C99 no existe");
        }

        System.out.println("Commits de Ana: " + repo.contarPorAutor("Ana"));
        System.out.println("Commits de Luis: " + repo.contarPorAutor("Luis"));

        System.out.println("Eliminar ultimo: " + repo.eliminarUltimoCommit());
        System.out.println("Total de commits: " + repo.cantidadCommits());
        System.out.println(repo.mostrarHistorial());
    }
}
