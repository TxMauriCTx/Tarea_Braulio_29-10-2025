package Tareas;

public class Pelicula {
    private String titulo;
    private String director;
    private int duracion;
    private int año;
    private String genero;
    private int calificacion;

    public Pelicula(String titulo, String director, int duracion, int anio, String genero, int calificacion) {
        this.titulo = titulo;
        this.director = director;
        this.duracion = duracion;
        this.año = anio;
        this.genero = genero;
        this.calificacion = calificacion;
    }
    public void esReciente() {
        if (año >= 2020)
            System.out.println(titulo + " es una película reciente.");
        else
            System.out.println(titulo + " no es una película reciente.");
    }

    public void esPeliculaLarga() {
        if (duracion > 150)
            System.out.println(titulo + " es una película larga.");
        else
            System.out.println(titulo + " no es una película larga.");
    }

    public void calcularDuracionHoras() {
        double horas = duracion / 60.0;
        System.out.println("La duración de " + titulo + " es de " + horas + " horas.");
    }

    public void esBienCalificada() {
        if (calificacion >= 4)
            System.out.println(titulo + " está bien calificada (" + calificacion + " estrellas).");
        else
            System.out.println(titulo + " no está bien calificada (" + calificacion + " estrellas).");
    }

    @Override
    public String toString() {
        return "Título: " + titulo + ", Director: " + director +
                ", Duración: " + duracion + " min, Año: " + año +
                ", Género: " + genero + ", Calificación: " + calificacion + " estrellas";
    }
}








