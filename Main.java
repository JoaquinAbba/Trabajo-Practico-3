import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Universidad universidad = new Universidad("Unvime");

        universidad.AgregarEstudiante(new Estudiante("Mateo", "JK33"));
        universidad.AgregarEstudiante(new Estudiante("Sofía", "ZE26"));
        universidad.AgregarEstudiante(new Estudiante("German", "TP12"));
        universidad.AgregarEstudiante(new Estudiante("Valentino", "MF40"));
        universidad.AgregarEstudiante(new Estudiante("Jesus", "IR48"));

        int opcion = 0, invalido = 0;
        do {
            opcion = invalido;
            System.out.println("\nUniversidad: " + universidad.getNombre() + "\n");
            System.out.println("1) Agregar estudiante");
            System.out.println("2) Buscar estudiante por legajo");
            System.out.println("3) Mostrar estado de la Tabla Hash");
            System.out.println("4) Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del estudiante: ");
                    String nombreEstudiante = sc.nextLine();
                    
                    System.out.print("Ingrese el número de legajo: ");
                    String legajoEstudiante = sc.nextLine();
                    
                   
                    Estudiante nuevo = new Estudiante(nombreEstudiante, legajoEstudiante);
                    universidad.AgregarEstudiante(nuevo);
                    break;

                
                case 2:
                    System.out.print("\nIngrese el número de legajo a buscar: ");
                    String legajoBuscar = sc.nextLine();
                    universidad.MostrarEstudiante(legajoBuscar);
                    break;

                case 3:
                    universidad.mostrarTablaHash();
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Opción no válida, ingrese nuevamente");
                    break;
            }
        } while (opcion != 4);

        sc.close();
    }
}