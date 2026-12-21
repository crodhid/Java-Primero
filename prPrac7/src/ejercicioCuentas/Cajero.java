package ejercicioCuentas;

public class Cajero implements MetodosCajero{

	private int bill10, bill20, bill50, bill100;
	private Cuenta c1;

	public Cajero(int bill10, int bill20, int bill50, int bill100) {
		super();
		this.bill10 = bill10;
		this.bill20 = bill20;
		this.bill50 = bill50;
		this.bill100 = bill100;
	}

	public int getBill10() {
		return bill10;
	}

	public void setBill10(int bill10) {
		this.bill10 = bill10;
	}

	public int getBill20() {
		return bill20;
	}

	public void setBill20(int bill20) {
		this.bill20 = bill20;
	}

	public int getBill50() {
		return bill50;
	}

	public void setBill50(int bill50) {
		this.bill50 = bill50;
	}

	public int getBill100() {
		return bill100;
	}

	public void setBill100(int bill100) {
		this.bill100 = bill100;
	}

	public Cuenta getC1() {
		return c1;
	}

	public void setC1(Cuenta c1) {
		this.c1 = c1;
	}

	@Override
	public String disponible() {
		return (bill10!=0?"Billetes de 10: " + this.bill10  : " ")+
				(bill20!=0?"\nBilletes de 20: " + this.bill20:" ")+
				(bill50!=0?"\nBilletes de 50: " + this.bill50:" ")+
				(bill100!=0?"\nBilletes de 100: " + this.bill100:" ");

	}

	@Override
	public void sacar(Cuenta ob, int NumSecreto, double cantidad) {
		int menos100 = 0, menos50 = 0, menos20 = 0, menos10 = 0, total = 0;
		double cantidadInicial = cantidad;
		if (NumSecreto == ob.getNumSecreto()) {
			if (ob.getSaldoActual()<cantidad) {
				System.out.println("No tienes dinero suficiente");
			}else {
				if (this.getBill100() >= (int)(cantidad / 100) ) {
					menos100 += cantidad/100;
					cantidad -= menos100 * 100;
				}
				if (this.getBill50() >= (int)(cantidad / 50)) {
					menos50 += cantidad / 50;
					cantidad -= menos50*50;
				}
				if (this.getBill20() >= (int)(cantidad / 20)) {
					menos20 += cantidad / 20;
					cantidad -= menos20 * 20;
				}
				if (this.getBill10() >= (int)(cantidad / 10)) {
					menos10 += cantidad / 10;
					cantidad -= menos10*10;
				}
				total = menos100 * 100 + menos50 * 50 + menos20 * 20 + menos10 * 10;
				if (total == cantidadInicial) {
					this.setBill100(this.getBill100() - menos100);
					this.setBill50(this.getBill50() - menos50);
					this.setBill20(this.getBill20() - menos20);
					this.setBill10(this.getBill10() - menos10);
					ob.setSaldoActual(ob.getSaldoActual() - cantidadInicial);
					System.out.println("Has retirado: " + cantidadInicial	 + "€");
				}else {
					System.out.println("No se ha podido sacar esa cantidad de dinero ");
				}
			}
		}
	}


	@Override
	public String toString() {
		return "El cajero tiene: " + this.getBill10() + " billetes de 10."+
				"\n" + this.getBill20() + " billetes de 20."+
				"\n" + this.getBill50() + " billetes de 50."+
				"\n" + this.getBill100() + " billetes de 100.";
	}


}
