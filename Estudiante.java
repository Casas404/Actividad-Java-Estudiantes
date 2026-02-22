public class Estudiante {
    String nombre;
    String Apellido_Paterno;
    String Apellido_Materno;
    int edad;
    String matricula;

    public Estudiante(String nombre, String Apellido_Paterno, String Apellido_Materno, int edad, String matricula) {
        this.nombre = nombre;
        this.Apellido_Paterno = Apellido_Paterno;
        this.Apellido_Materno = Apellido_Materno;
        this.edad = edad;
        this.matricula = matricula;
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido_Paterno: " + Apellido_Paterno);
        System.out.println("Apellido_Materno: " + Apellido_Materno);
        System.out.println("Edad: " + edad);
        System.out.println("Matrícula: " + matricula);
    }

    public void cumplirAnios() {
        edad++;
    }
}