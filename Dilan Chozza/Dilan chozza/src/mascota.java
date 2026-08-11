public class mascota {

    // Atributos privados:
    private String nombre;
    private int edad;
    private String especie;

    public mascota(String nombre, int edad, String especie) {
        this.nombre = nombre;
        this.edad = edad;
        this.especie = especie;
    }

    // Get y Set (a continuación de los atributos)

    // Devuelve el nombre:
    public String getNombre() {
        return nombre;
    }

    // Modifica el nombre:
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Devuelve la edad:
    public int getEdad() {
        return edad;
    }

    // Modifica la edad:
    public void setEdad(int edad) {
        this.edad = edad;
    }

    // Devuelve la raza:
    public String getespecie() {
        return especie;
    }

    // Modifica la raza:
    public void setespecie(String raza) {
        this.especie = especie;
    }

    public String datos(){
        return nombre + "-" + edad + "-" + especie;
    }
}