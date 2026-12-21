package Urna;

public class UrnaTrampa extends Urna{

	public UrnaTrampa(int blancas, int negras) {
		super(blancas, negras);
	}

	public void sacaBolaTrampa() {
		int transformacion = (int) (Math.random()*500+1);
		int blancoNegro = (int) (Math.random()*2+1);
		
		super.sacaBola();
		
		if (transformacion == 1) {
			if (blancoNegro == 1) {
				super.setBlancas(super.getBlancas() + 1);
				super.setNegras(super.getNegras() - 1);
			}else {
				super.setNegras(super.getNegras() +1);
				super.setBlancas(super.getBlancas() - 1);
			}
		}
	}
	
	
}
