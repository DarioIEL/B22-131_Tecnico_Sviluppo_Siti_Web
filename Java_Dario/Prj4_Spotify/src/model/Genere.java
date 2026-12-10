package model;

public enum Genere {
	POP("Pop"),
	ROCK("Rock"),
	JAZZ("Jazz"),
	RNB("RnB"),
	CLASSICA("Classica"),
	BLUES("Blues"),
	RAP("Rap/Hip-Hop"),
	ALTRO("Altro");
	
	private final String etichetta;
	
	Genere(String etichetta){
		this.etichetta = etichetta;
	}

	public String getEtichetta() {
		return etichetta;
	}
	
	

}
