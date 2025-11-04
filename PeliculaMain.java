package Tareas;

public class PeliculaMain {
    public static void main(String[] args) {
        Pelicula peli1 = new Pelicula("Dune: Parte Dos","Denis Villeneuve",165,2024,"Ciencia ficción",5);
        Pelicula peli2 = new Pelicula("Oppenheimer","Christopher Nolan",180,2023,"Drama histórico",5);
        Pelicula peli3 = new Pelicula("Avatar", "James Cameron", 192, 2022, "Aventura", 4);
        Pelicula peli4 =  new Pelicula("Spider-Man", "Joaquim Dos Santos", 140, 2023, "Animación Acción", 4);
        Pelicula peli5 = new Pelicula("La La Land", "Damien Chazelle", 128, 2016, "Musical Romance", 5);

        peli1.esReciente();
        peli1.calcularDuracionHoras();

        peli2.calcularDuracionHoras();
        System.out.println(peli1.toString());




    }

}
