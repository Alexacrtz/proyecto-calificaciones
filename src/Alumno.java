public class Alumno {

    private String nombre;
    private double[] calificaciones;

    // Constructor
    public Alumno(String nombre, double[] calificaciones) {
        this.nombre = nombre;
        this.calificaciones = calificaciones;
    }

    public double calcularPromedio(double[] calificaciones) {
        double suma = 0;
        for (double cal : calificaciones) {
            suma += cal;
        }
        return suma / calificaciones.length;
    }

    public char obtenerCalificacion(double promedio) {
        if (promedio <= 50) return 'F';
        if (promedio <= 60) return 'E';
        if (promedio <= 70) return 'D';
        if (promedio <= 80) return 'C';
        if (promedio <= 90) return 'B';
        return 'A';
    }

    public void imprimirResultados(String nombre, double promedio, char calificacion) {
        System.out.println("Nombre del estudiante: " + nombre);
        System.out.println("Calificación 1: " + calificaciones[0]);
        System.out.println("Calificación 2: " + calificaciones[1]);
        System.out.println("Calificación 3: " + calificaciones[2]);
        System.out.println("Calificación 4: " + calificaciones[3]);
        System.out.println("Calificación 5: " + calificaciones[4]);
        System.out.printf("Promedio: %.2f%n", promedio);
        System.out.println("Calificación: " + calificacion);
    }

    public static void main(String[] args) {
        String nombre = "Rosa Martínez";
        double[] califs = {85, 92, 78, 95, 88};

        Alumno alumno = new Alumno(nombre, califs);

        double promedio = alumno.calcularPromedio(califs);
        char cal = alumno.obtenerCalificacion(promedio);
        alumno.imprimirResultados(nombre, promedio, cal);
    }

}