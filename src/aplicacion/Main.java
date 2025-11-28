package aplicacion;

import dominio.Alumno;
import excepcion.ErrorFicheroNotasException;
import excepcion.NotaInvalidaRuntimeException;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        String FICHERO_PRUEBA = "notas_test.txt";
        GestorNotas gestor = new GestorNotas();

        // --- 1. Lista inicial con alumno fuera de rango ---
        List<Alumno> listaInicial = Arrays.asList(
                new Alumno("Juan", 7.5),
                new Alumno("Ana", 9.25),
                new Alumno("Roberto", 3.0),
                new Alumno("Pedro", 12.0)  // Nota fuera de rango
        );

        // --- 2. Escritura e inserción de un error de formato ---
        try {
            gestor.guardarAlumnos(listaInicial, FICHERO_PRUEBA);
            System.out.println("Datos iniciales escritos.");

            // Añadir línea con error de formato
            try (PrintWriter pw = new PrintWriter(new FileWriter(FICHERO_PRUEBA, true))) {
                pw.println("Maria Lopez,nota_mala_aqui");
            }

        } catch (ErrorFicheroNotasException | IOException e) {
            System.err.println("\n*** ERROR CRÍTICO AL INICIALIZAR DATOS. ***");
            System.err.println(e.getMessage());
            return;
        }

        // --- 3. Lectura y captura de errores ---
        try {
            System.out.println("\n--- Intentando cargar los alumnos ---");
            List<Alumno> listaCargada = gestor.cargarAlumnos(FICHERO_PRUEBA);

            System.out.println("\n--- Alumnos cargados correctamente: ---");
            listaCargada.forEach(System.out::println);

        } catch (NotaInvalidaRuntimeException e) {
            System.err.println("\n*** NOTA INVÁLIDA DETECTADA DESDE MAIN ***");
            System.err.println(e.getMessage());

        } catch (ErrorFicheroNotasException e) {
            System.err.println("\n*** ERROR EN EL PROCESO DE CARGA DE DATOS ***");
            System.err.println("Causa principal: " + e.getMessage());
            if (e.getCause() != null) {
                System.err.println("Detalles del error original: " + e.getCause().getMessage());
            }
        }

        // --- 4. Prueba de eliminación segura del fichero ---
        try {
            gestor.eliminarFichero(FICHERO_PRUEBA);
            System.out.println("Fichero eliminado correctamente: " + FICHERO_PRUEBA);
        } catch (ErrorFicheroNotasException e) {
            System.err.println("\n*** ERROR AL ELIMINAR EL FICHERO ***");
            System.err.println("Causa: " + e.getMessage());
        }
    }
}
