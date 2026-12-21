package prPracAñoPasado;

public class Test {
    public static void main(String[] args) {
    	
    	// ------------------------------------------------------------------------
        // Prueba clase UtilidadesVehiculos
    	// ------------------------------------------------------------------------
    	System.out.println("2 kilometros = " + MetodosDeClase.kmAMilla(2) + " millas");
    	System.out.println("2 millas = " + MetodosDeClase.millaAKm(2) + " kilometros");
    	System.out.println(MetodosDeClase.costeCombustible(100, 0.2f, 0.8f));
    	
    	
    	// ------------------------------------------------------------------------
        // Prueba clase clientes
    	// ------------------------------------------------------------------------
        Cliente cliente1 = new Cliente("Juan Pérez", "12345678A", "600123456");
        Cliente cliente2 = new Cliente("María López", "87654321B");
        Cliente cliente3 = new Cliente("Manuel García", "222333444X" , "604987654");
        cliente3.setVip(true);
        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println(cliente3);


       	// ------------------------------------------------------------------------
        // Prueba clases Vehículo, Turismo y Furgoneta
       	// ------------------------------------------------------------------------
        Turismos turismo1 = new Turismos("ABC1234", "Hyundai Tucson", 5, 50, 0.04F, "SUV", true);
        Turismos turismo2 = new Turismos("DEF5678", "Ford Focus", 7, 70, 0.08F, "Compacto", false);
        Furgoneta furgoneta1 = new Furgoneta("XYZ5678", "Renault Kangoo", 3, 60, 0.09f, 6);

        System.out.println(turismo1);
        System.out.println(turismo2);
        System.out.println(furgoneta1);

        System.out.println("Consumo a los 100km del Hyundai Tucson: " + turismo1.consumo100KM(0.90));
        System.out.println("Consumo a los 100km del Ford Focus: " + turismo1.consumo100KM(1.10));
        System.out.println("Consumo a los 100km del Renault Kangoo: " + turismo1.consumo100KM(1));
        
      	// ------------------------------------------------------------------------
        // Prueba clase Reserva
       	// ------------------------------------------------------------------------
        Reserva reserva1 = new Reserva(cliente1, turismo1, 3, true);
        Reserva reserva2 = new Reserva(cliente2, furgoneta1, 2, false);
        Reserva reserva3 = new Reserva(cliente3, furgoneta1, 2, false);


        System.out.println(reserva1);
        System.out.println(reserva2);
        System.out.println(reserva3);
        System.out.println(reserva1.toStringDetallado());
        System.out.println(reserva2.toStringDetallado());
        System.out.println(reserva3.toStringDetallado());
     }
}





