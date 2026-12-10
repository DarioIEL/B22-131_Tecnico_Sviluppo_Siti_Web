package lezione09_interfacce;

//Posso implementare più interfacce
public class Rettangolo implements Calcolabile, Presentabile{
	
	private double lato1, lato2;
	private double area, perimetro;
	

	public Rettangolo(double lato1, double lato2) {
		this.lato1 = lato1;
		this.lato2 = lato2;
		calcolaArea();
		calcolaPerimetro();
	}

	
	
	@Override
	public double calcolaArea() {
		area = lato1 * lato2;
		return area;
	}

	@Override
	public double calcolaPerimetro() {
		perimetro = (lato1 + lato2) * 2;
		return perimetro;
	}
	
	@Override
	public double calcolaPerimetro(double lati) {
		
		return 0;
	}



	@Override
	public String presentaForma() {
		String presentazione = "Ciao, la mia area: " + this.area + " e perimetro: " + this.perimetro + ". Il mio num preferito è " + Presentabile.VALORE_COSTANTE;
		return presentazione;
	}

	

}
