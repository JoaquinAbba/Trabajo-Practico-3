public class Universidad {
    
    private IndiceEstudiantes indice;
    private String nombre;


    public Universidad(String nombre) {
        this.nombre = nombre;
        this.indice = new IndiceEstudiantes(17, 0.7);
    }

      public void AgregarEstudiante(Estudiante e) {
        this.indice.insertar(e);

    }

    public Estudiante BuscarEstudiante(String legajo){
        return (this.indice.buscar(legajo));

    }

    private int hash(String clave) { 
    
        int sumaASCII=0;
            for (int i = 0; i < clave.length(); i++) {

                char caracter = clave.charAt(i);

                int ASCII = (int) caracter; 

    
                sumaASCII+= ASCII;
                
            }

        return sumaASCII; 

    }

    public void MostrarEstudiante(String legajo) {
        
        Estudiante estudianteEncontrado = this.BuscarEstudiante(legajo);
        if (estudianteEncontrado != null) {
            System.out.println("Estudiante encontrado:");
            System.out.println("Nombre: " + estudianteEncontrado.getNombre());
            System.out.println("Legajo: " + estudianteEncontrado.getLegajo());
            System.out.println("ASCII: " + this.hash(legajo));
        } else {
            System.out.println("El estudiante no fue encontrado.");
        }

    }

    public void mostrarTablaHash() {
        this.indice.mostrarTabla();
    }

    public String getNombre() {
        return nombre;
    }
}

