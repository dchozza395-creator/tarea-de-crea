class alumno {

    // Atributos privados
    private String nombre;
    private int edad;

    // Constructor
    alumno(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    // Método adicional: aprobado (nota mayor a 100)
    // Devuelve True (verdadero) si la nota es mayor a 100
    // De lo contrario, devuelve False (falso)
    public boolean aprobado() {
        return edad > 5;
    }

    // Mostrar datos del alumno
    public String mostrar() {
        return nombre + " - " + edad;
    }
}