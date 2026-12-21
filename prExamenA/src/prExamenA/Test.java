package prExamenA;

import java.util.ArrayList;
import java.util.List;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Prueba de los asistentes
		AsistenteGeneral a1 = new AsistenteGeneral("24000111L", "Pedro", "01/01/2011", "02/03/2026", true);
		System.out.println(a1);
		
		AsistenteGeneral a2 = new AsistenteGeneral("23999888X", "Beatriz", "01/01/2001", "27/02/2026", false);
		System.out.println(a2);
		
		AsistenteVIP a3 = new AsistenteVIP("25123123P", "Lucía", "01/01/1996", "01/02/2026", "Pack camiseta + tasa");
		System.out.println(a3);
		
		AsistenteExpositor a4 = new AsistenteExpositor("25777444V", "Sebastián", "01/01/1988", "17/02/2026", "Integram S.L.");
		System.out.println(a4);
		
		//PRUEBA DEL TALLER
		
		
		Taller t1 = new Taller("Pixel Art", "Miriam García", EnumTematica.COMIC, 22);
		System.out.println(t1.toStringDetallado());
		
		t1.admitirAlumno(a1);
		t1.admitirAlumno(a2);
		System.out.println(t1.toStringDetallado());
		
		
		//Pruebas propias
//		for (EnumTematica enu : EnumTematica.values()) {
//			System.out.println(enu);
//		}
//		
//		int cont = 0;
//		while (cont != 30) {
//			System.out.println((int)(Math.random()*21+10));
//			cont++;
//		}
		
		//TEST DE AGENDA TALLERES
		AgendaTalleres ag1 = new AgendaTalleres();
		System.out.println(ag1.asignarTaller(2, 2, t1));
		System.out.println(ag1);
		
		System.out.println(ag1.generarInformeOcupacion());
		
		System.out.println(ag1.buscarTalleresPorTematica(EnumTematica.COMIC));
		
		
		//Test de gestion evento
		GestionEvento gest1 = new GestionEvento();
		gest1.añadeInscripcion(a1);
		gest1.añadeInscripcion(a2);
		gest1.añadeInscripcion(a3);
		gest1.añadeInscripcion(a4);
		System.out.println(gest1.compruebaInscripcion("24000111L"));
		System.out.println("Asistente borrado: \n" + gest1.borraInscripcion("24000111L"));
		System.out.println(gest1.inscripcionAleatoria(a1, ag1));
		
		System.out.println(gest1);
		
	}

}
