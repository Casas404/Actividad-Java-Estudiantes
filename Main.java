public class Main {
    public static void main(String[] args) {

        Estudiante estudiante1 = new Estudiante("Luis", "Casas", "Almaguer", 22, "M001");
        Estudiante estudiante2 = new Estudiante("Ana","Casas", "Almaguer", 21, "M002");
        Estudiante estudiante3 = new Estudiante("Arlett", "Fonseca", "Rubio", 22, "M003");

        estudiante1.mostrarDatos();
        System.out.println("------");
        estudiante2.mostrarDatos();
        System.out.println("------");
        estudiante3.mostrarDatos();
    }
}