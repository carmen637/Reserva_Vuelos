import java.util.Scanner;

public class reservaVuelos {

    public static void main(String[] args) {
        Vuelo v1 = new Vuelo("1234", "Madrid", "París", 8);
        Vuelo v2 = new Vuelo("5678", "Barcelona", "Roma", 4);
       
        int vueloUsuario;
        String nombrePasajero;
        String numeroPasaporte;
        Vuelo vueloU;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Ingrese su nombre");
        nombrePasajero = teclado.nextLine();

        System.out.println("Ingrese su número de pasaporte");
        numeroPasaporte = teclado.nextLine();


        System.out.println("Seleccione un vuelo 1 o 2");
        vueloUsuario = teclado.nextInt();


        if (vueloUsuario == 1) {
                vueloU = v1;   
        }else{
                vueloU = v2;
        }
        
        //Verificamos asientos disponibles con la funcion mostrarInfoVuelo
        vueloU.mostrarInformacionVuelo();

        //funcion reservarAsiento
        vueloU.reservarAsiento(vueloUsuario);

        //funcion mostrar reserva
        Reserva r = new Reserva(nombrePasajero, numeroPasaporte, vueloU);
        r.mostrarInformacionReserva();

    }

}

class Vuelo {
    // Atributos
    String numeroVuelo;
    String origen;
    String destino;
    int asientosDisponibles;

    // Constructor
    Vuelo(String numeroVuelo, String origen, String destino, int asientosDisponibles) {
        this.numeroVuelo = numeroVuelo;
        this.origen = origen;
        this.destino = destino;
        this.asientosDisponibles = asientosDisponibles;

    }

    // Metodo reservarAsiento. Lo pongo en void porque no me va a dar un valor de
    // vuelta, sino que o resta 1 a los asientos disponibles o muestra un mensaje de
    // que está lleno
    public void reservarAsiento(int asientosDisponibles) {
        if (this.asientosDisponibles > 0) {
            this.asientosDisponibles = this.asientosDisponibles - 1;
            System.out.println("Ya tiene su asiento reservado. Quedan " + this.asientosDisponibles + " asientos");
        } else {
            System.out.println("El vuelo está lleno");
        }
    }
    //Metodo mostrarInformacionVuelo. Void porque solo imprimo un mensaje
    public void mostrarInformacionVuelo(){
        System.out.println("Información de su vuelo. Numero de vuelo: " + this.numeroVuelo + " Origen: " + this.origen + " Destino: " + this.destino + " Asientos disponibles: " + this.asientosDisponibles);

    }
    @Override
    public String toString(){
        return "Información de su vuelo. Numero de vuelo: " + this.numeroVuelo + " Origen: " + this.origen + " Destino: " + this.destino + " Asientos disponibles: " + this.asientosDisponibles;
    }
}

class Reserva {
    // Atributos
    String nombrePasajero;
    String numeroPasaporte;
    Vuelo vuelo;

    //Constructor
    Reserva(String nombrePasajero, String numeroPasaporte, Vuelo vuelo){
    this.nombrePasajero = nombrePasajero;
    this.numeroPasaporte = numeroPasaporte;
    this.vuelo = vuelo;

    }

    //Metodo mostrarInformacionReserva.
    public void mostrarInformacionReserva(){
        System.out.println("Información de la reserva. Nombre: " + this.nombrePasajero + " Número de pasaporte: " + this.numeroPasaporte + " Datos del vuelo reservado: " + this.vuelo);
    }

    @Override
    public String toString(){
        return "Información de la reserva. Nombre: " + this.nombrePasajero + " Número de pasaporte: " + this.numeroPasaporte + " Datos del vuelo reservado: " + this.vuelo;
    }

}
