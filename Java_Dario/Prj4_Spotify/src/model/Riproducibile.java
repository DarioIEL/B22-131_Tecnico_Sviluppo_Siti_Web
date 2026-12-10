package model;

public interface Riproducibile {

	String riproduci();
	
	//Metodo comune che posso anche ridefinire
	default String presentaAnteprima() {
		return "Stai ascoltando i primi 10 secondi...";
	}
}
