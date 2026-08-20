package PracticaLibroCalificaciones;

public class LibroCalificaciones {

    private String nombreDelCurso;
    private String nombreDelProfesor;
    private int horasDelCurso;

    public LibroCalificaciones() {
       
    }

    public LibroCalificaciones(String nombreCurso, String nombreProfesor, int horasCurso) {
        this.nombreDelCurso = nombreCurso;
        this.nombreDelProfesor = nombreProfesor;
        this.horasDelCurso = horasCurso;
    }

    public void establecerNombreDelCurso(String nombreCurso, String nombreProfesor, int horasCurso) {
        
    }

    public String obtenerNombreDelCurso() {
        return nombreDelCurso;
    }

    public String obtenerNombreDelProfesor() {
        return nombreDelProfesor;
    }

    public int obtenerHorasDelCurso() {
        return horasDelCurso;
    }

    public String setNombreDelCurso(String nombreCurso) {
        this.nombreDelCurso = nombreCurso;
        return nombreDelCurso;
    }

    public String setNombreDelProfesor(String nombreProfesor) {
        this.nombreDelProfesor = nombreProfesor;
        return nombreDelProfesor;
    }

    public int setHorasDelCurso(int horasCurso) {
        this.horasDelCurso = horasCurso;
        return horasCurso;
    }

    public void mostrarMensaje(){
        System.out.printf("Bienvenido al libro de calificaciones para  \n%s\n", obtenerNombreDelCurso());
        System.out.printf("El profesor asignado es %s\n", obtenerNombreDelProfesor());
        System.out.printf("Las horas del curso son: %d\n", obtenerHorasDelCurso());
    }
}
