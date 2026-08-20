package PracticaLibroCalificaciones;

import java.util.Scanner;

public class PruebaLibroCalificaciones {


    public static void main (String [] args )
    {
        LibroCalificaciones miLibroCalificaciones = new LibroCalificaciones();
        LibroCalificaciones miLibroCalificacionesinicado = new LibroCalificaciones("Programacion III", "Ana Luisa", 4);
        Scanner entrada = new Scanner(System.in);

        System.out.printf("El nombre inicial del curso: es %s\n", miLibroCalificacionesinicado.obtenerNombreDelCurso());
        System.out.printf("El profesor es: %s\n", miLibroCalificacionesinicado.obtenerNombreDelProfesor());
        System.out.printf("y las horas a la semana son: %d\n", miLibroCalificacionesinicado.obtenerHorasDelCurso());
        
        System.out.print("Ingrese el nombre del curso: ");
        String nombreCurso = entrada.nextLine();
        System.out.print("Ingrese el nombre del profesor: ");
        String nombreProfesor = entrada.nextLine();
        System.out.print("Ingrese las horas del curso a la semana: ");
        int horasCurso = entrada.nextInt();
        entrada.nextLine(); // Consume el salto de línea pendiente

        miLibroCalificaciones = new LibroCalificaciones(nombreCurso, nombreProfesor, horasCurso);
        miLibroCalificaciones.mostrarMensaje();
        
        System.out.println("Vamos a cambiar los datos del curso");
        System.out.print("Ingrese el nombre del curso nuevo: ");
        nombreCurso = entrada.nextLine();
        System.out.print("Ingrese el nombre del profesor nuevo: ");
        nombreProfesor = entrada.nextLine();
        System.out.print("Ingrese las horas del curso a la semana: ");
        horasCurso = entrada.nextInt();
        entrada.nextLine(); // Consume el salto de línea pendiente

        miLibroCalificaciones.setNombreDelCurso(nombreCurso);
        miLibroCalificaciones.setNombreDelProfesor(nombreProfesor);
        miLibroCalificaciones.setHorasDelCurso(horasCurso);
        miLibroCalificaciones.mostrarMensaje();

        entrada.close();
    }
}
