package Lab03.modelo;

public class Estudiante {

    // Atributo privado para el número de carnet (encapsulado)
    private String carnet;

    // Atributo privado para el nombre completo del estudiante
    private String nombre;

    // Atributo privado para la carrera que cursa
    private String carrera;

    // Constructor: se ejecuta con 'new' para inicializar los 3 atributos
    public Estudiante(String carnet, String nombre, String carrera) {
        // 'this.carnet' es el atributo; 'carnet' es el valor recibido en el parámetro
        this.carnet = carnet;

        // Asigna el nombre recibido al atributo de la clase
        this.nombre = nombre;

        // Asigna la carrera recibida al atributo de la clase
        this.carrera = carrera;
    }

    // Getter público que permite leer el carnet
    public String getCarnet()  { return carnet; }

    // Getter público que permite leer el nombre
    public String getNombre() { return nombre; }

    // Getter público que permite leer la carrera
    public String getCarrera() { return carrera; }

    @Override
// Sobrescribe toString() para imprimir el estudiante de forma legible
    public String toString() {
        // Concatena carnet, nombre y carrera con el formato "carnet - nombre (carrera)"
        return carnet + " - " + nombre + " (" + carrera + ")";
    }



}
