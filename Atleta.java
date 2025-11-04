package Tareas;

public class Atleta {
    private String nombre;
    private String deporte;
    private int edad;
    private double peso;
    private double altura;
    private int medallas;

    public Atleta(String nombre, String deporte, int edad, double peso, double altura, int medallas) {
        this.nombre = nombre;
        this.deporte = deporte;
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
        this.medallas = medallas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public int getMedallas() {
        return medallas;
    }

    public void setMedallas(int medallas) {
        this.medallas = medallas;
    }

    public void calcularIMC() {
        double imc = peso / (altura * altura);
        System.out.println(nombre + " tiene un IMC de " + imc);
    }


    public void esJoven() {
        if (edad < 25)
            System.out.println(nombre + " es un atleta joven.");
        else
            System.out.println(nombre + " no es un atleta joven.");
    }

    public void agregarMedalla() {
        medallas++;
        System.out.println(nombre + " ha ganado una medalla más. Total: " + medallas);
    }
    public void esAtletaDestacado() {
        if (medallas > 5)
            System.out.println(nombre + " es un atleta destacado");
        else
            System.out.println(nombre + " aún no es un atleta destacado.");
    }

    @Override
    public String   toString() {
        return "Atleta{" +
                "Nombre: " + nombre +
                ", Deporte: " + deporte +
                ", Edad: " + edad +
                ", Peso: " + peso + " kg" +
                ", Altura: " + altura + " m" +
                ", Medallas: " + medallas;
    }
}
