
public class Test {

	public static void main(String[] args) {
		Juego eaSports = new Juego("EA Sports FC", Plataforma.XBOX, 41);
		Juego marioKart = new Juego("Mario Kart", Plataforma.NINTENDO, 43);
		Juego dragonBall = new Juego("Dragon Ball", Plataforma.PC, 42);
		Juego superMario = new Juego("Super Mario Bros", Plataforma.XBOX, 40);
		Juego finalFantasy = new Juego("Final Fantasy", Plataforma.PLAYSTATION, 45);
		
		System.out.println(eaSports);
		
		String [] juegos = new String [5];
        juegos[0] = "Ea Sports FC";
        juegos[1] = "Mario Kart";
        juegos[2] = "Dragon Ball";
        juegos[3] = "Super Mario Bros";
        juegos[4] = "Final Fantasy";
		
		Ventas v1 = new Ventas(juegos);
		
		System.out.println(v1);
		
		System.out.println(v1.toStringVentasJuego());
		System.out.println(v1.toStringVentasPlataforma());

		System.out.println(v1.ventasJuegoEnUnaPlataforma("Ea sports fc", Plataforma.PLAYSTATION));


	}

}


