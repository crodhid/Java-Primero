public class Ventas {
    private int [][] posiblesVentas;
    private String  [] nombreJuegosMasVendidos;

    public Ventas(String[] nombreJuegosMasVendidos) {
        this.nombreJuegosMasVendidos = nombreJuegosMasVendidos;
        //Le doy el espacio en filas dependiendo del nombre de los juegos mas vendidos
        // y en columnas por las distintas plataformas que tenemos
        this.posiblesVentas = new int[nombreJuegosMasVendidos.length][4];
        
        for (int index = 0; index < posiblesVentas.length; index++) {
            for (int i = 0; i < posiblesVentas[index].length; i++) {
                posiblesVentas[index][i] = (int)(Math.random()*49);
            }
        }
    }

    @Override
    public String toString(){
        String cad = "SIMULACION VENTAS MENSUALES";
        cad += "\nPLAYSTATION \tXBOX \tNINTENDO \tPC\n";
        int cont = 0;
        for (int i = 0; i < posiblesVentas.length; i++) {
            for (int j = 0; j < posiblesVentas[i].length; j++) {
                cad += posiblesVentas[i][j] +"\t";
            }
            cad+= "(" + nombreJuegosMasVendidos[cont] +")\n";
            cont++;
        }

        return cad;
    }


    public int[] getTotalVentasJuego(){
        int [] totalVentasJuego = new int[nombreJuegosMasVendidos.length];
        int cont = 0;
        int suma = 0;
        for (int i = 0; i < posiblesVentas.length; i++) {
            for (int j = 0; j < posiblesVentas[i].length; j++) {
                suma += posiblesVentas[i][j];
            }
            totalVentasJuego[cont] = suma;
            cont++;
            suma = 0;
    }

    return totalVentasJuego;
}


    public String toStringVentasJuego(){
        String cad = "Ventas totales por juego en las diferentes plataformas";
        int cont = 0;

        while (cont < getTotalVentasJuego().length) {
            cad+= "\n\t" + nombreJuegosMasVendidos[cont] + ": " + getTotalVentasJuego()[cont];
            cont++;
        }
        return cad;
    }

    public int[] getTotalVentasPlataforma(){
        int [] ventasPlataforma = new int[4];

         for (int i = 0; i < posiblesVentas.length; i++) {
            for (int j = 0; j < posiblesVentas[i].length; j++) {
                if (j == 0) {
                    ventasPlataforma[0] += posiblesVentas[i][j];
                }
                if (j == 1) {
                    ventasPlataforma[1] += posiblesVentas[i][j];
                }
                if (j == 2) {
                    ventasPlataforma[2] += posiblesVentas[i][j];
                }
                if (j == 3) {
                    ventasPlataforma[3] += posiblesVentas[i][j];
                }
            }

    }

    return ventasPlataforma;

    }


    public String toStringVentasPlataforma(){
        String cad = "Ventas totales de juegos por plataformas"+
        "\n\tPLAYSTATION:" + getTotalVentasPlataforma()[0]+
        "\n\tXBOX:" + getTotalVentasPlataforma()[1]+
        "\n\tNINTENDO:" + getTotalVentasPlataforma()[2]+
        "\n\tPC:" + getTotalVentasPlataforma()[3];

        return cad;
        
    }


    public int ventasJuegoEnUnaPlataforma(String nombreJuego, String nombrePlataforma){
        int numeroPlataforma = 0;
        int numeroJuego = 0;
        if (nombrePlataforma.equalsIgnoreCase("playstation") ) {
            numeroPlataforma = 0;
        }
        if (nombrePlataforma.equalsIgnoreCase("xbox")) {
            numeroPlataforma = 1;
        }
        if (nombrePlataforma.equalsIgnoreCase("nintendo")) {
            numeroPlataforma = 2;
        }
        if (nombrePlataforma.equalsIgnoreCase("pc")) {
            numeroPlataforma = 3;
        }

        for (int i = 0; i < nombreJuegosMasVendidos.length; i++) {
            if (nombreJuegosMasVendidos[i].equalsIgnoreCase(nombreJuego)) {
                numeroJuego = i;
            }
        }

        return posiblesVentas[numeroJuego][numeroPlataforma];
    }

    // public Juego[] getJuegosMasVendidos(int num) {
	// 	/*Juego[] juegos =  this.masVendidos;
	// 	Juego[] nMasVendidos = new Juego[num];
		
	// 	Arrays.sort(juegos, (o1,o2) -> {return o2.getUnidadesVendidas() - o1.getUnidadesVendidas();});
		
	// 	for(int i=0; i<num; i++) {
	// 		nMasVendidos[i] = juegos[i];
	// 	}
		
	// 	return nMasVendidos;*/
		
	// 	int [][] copiaVentas = this.posiblesVentas;
	// 	int cont=0;
	// 	int filaMax = 0;
	// 	int columMax = 0;
	// 	Juego[] nMasVendidos = new Juego[num];
		
	// 	for(int fil=0; fil<this.masVendidos.length && cont<3; fil++) {
	// 		for(int col=0; col<copiaVentas[0].length; col++) {
	// 			if(copiaVentas[fil][col]>copiaVentas[filaMax][columMax]) {
	// 				filaMax=fil;
	// 				columMax=col;
	// 			}
					
	// 		}
	// 			nMasVendidos[cont] = new Juego(this.masVendidos[filaMax].getNombre(), Plataforma.values()[columMax], this.ventas[filaMax][columMax]);
	// 			cont++;
	// 			copiaVentas[filaMax][columMax] = -1;
	// 	}
		
	// 	Arrays.sort(nMasVendidos, (o1,o2) -> {return o2.getUnidadesVendidas()-o1.getUnidadesVendidas();});
		
	// 	return nMasVendidos;
	// }

}
