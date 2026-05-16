
public class IndiceEstudiantes {
    Estudiante[] tabla;
    private int tamaño;
    private double factorCargaMax;
    private int cantidadActual;

    public IndiceEstudiantes(int tamaño, double factorCargaMax) { 
        this.tamaño = tamaño;
        this.factorCargaMax = factorCargaMax;
        this.cantidadActual = 0;
        this.tabla = new Estudiante[tamaño]; 


    }

    private int hash(String clave) { 
    
        int sumaASCII=0;
            for (int i = 0; i < clave.length(); i++) {

                char caracter = clave.charAt(i);

                int ASCII = (int) caracter; 

    
                sumaASCII+= ASCII;
                
            }
        int totalASCII = sumaASCII % 17;
        return totalASCII; 

    }


    public void insertar(Estudiante e) { 

        double factorCargaFuturo = (double) (cantidadActual+1) / tamaño;

        if (factorCargaFuturo > factorCargaMax) {
            System.out.println("No se puede insertar el estudiante. Factor de carga máximo excedido.");
            return;
        }

        String clave = e.getLegajo();
        int HashBase = hash(clave);
        int Intentos = 0;
        int PosicionActual = HashBase;

        while (tabla[PosicionActual] != null  && Intentos<tamaño) {
            System.out.println("Colisión en la posición: " + PosicionActual );
            Intentos++;
            PosicionActual = (HashBase + Intentos*Intentos) % tamaño;
        }

        if (tabla[PosicionActual] == null) {
                
            tabla[PosicionActual] = e;
            cantidadActual++;
            System.out.println("Estudiante insertado en la posición: " + PosicionActual + " con " + Intentos + " colisiones");

            
        }
            else {
                System.out.println("No se pudo insertar el estudiante. La tabla está llena.");
        }


     }


    public Estudiante buscar(String legajo) {

        int hashBase = hash(legajo);
        int intentos = 0;
        int posicionActual = hashBase;

        while (intentos < tamaño) {
            
            
            if (tabla[posicionActual] == null) {
                return null; 
            }

            if (tabla[posicionActual].getLegajo().equals(legajo)) {

                System.out.println("\nPosición tabla hash: " + posicionActual + "\nIntentos:" + intentos);
                    return tabla[posicionActual]; 
            }
        
            intentos++;
            posicionActual = (hashBase + (intentos * intentos)) % tamaño;
        }

        System.out.println("El estudiante no se encuentra almacenado en la tabla Hash");
        return null; 
    }

    public void mostrarTabla() {
        System.out.println("\nContenido de la tabla hash:");
        for (int i = 0; i < tamaño; i++) {
            if (tabla[i] != null) {
                System.out.println("Posición " + i + ": " + tabla[i]);
            } else {
                System.out.println("Posición " + i + ": null");
            }
        }
    }


}