package lezione09_interfacce;

//La parola chiave per le interfacce è "implements"
public class Cerchio implements Calcolabile, Presentabile{

	private double area, raggio, perimetro;
	
	public Cerchio(double raggio) {
		this.raggio = raggio;
	}

	@Override
	public double calcolaArea() {
		area = Math.PI * Math.pow(raggio, 2);
		return area;
	}

	@Override
	public double calcolaPerimetro() {
		perimetro = 2 * Math.PI * raggio;
		return perimetro;
	}

	@Override
	public String presentaMisurazioni() {
		String misure = "Il perimetro vale: " + calcolaPerimetro() + " - L'area vale: " + calcolaArea();
		return misure;
	}

	@Override
	public double calcolaPerimetro(double lati) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String presentaForma() {
		String presentazione = "Il perimetro vale: " + calcolaPerimetro() +  "- L'area vale: " + calcolaArea(); 
		return presentazione;
	}

	
	
	
	
}
