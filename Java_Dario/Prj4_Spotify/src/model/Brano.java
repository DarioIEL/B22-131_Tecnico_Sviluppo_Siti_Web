package model;

public abstract class Brano implements Riproducibile, Comparable<Brano>{
	
	private static int contatore = 0;
	
	private final int id;
	private String titolo;
	private int durataSecondi;
	
	public Brano(String titolo, int durataSecondi) {
		this.id = ++contatore;
		this.titolo = titolo;
		this.durataSecondi = durataSecondi;
	}

	public int getId() {return id;}
	public String getTitolo() {return titolo;}
	public int getDurata() {return durataSecondi;}

	public void setTitolo(String titolo) {
		if(titolo == null || titolo.isBlank()) {
			throw new IllegalArgumentException("Il titolo non può essere vuoto");
		}
		this.titolo = titolo.trim();
	}

	public void setDurata(int durataSecondi) {
		if(durataSecondi < 0 || durataSecondi > 4 * 3600) throw new IllegalArgumentException("Durata non valida");
		
		this.durataSecondi = durataSecondi;
	}
	
	
	public String durataFormattata() {
		String durata = durataSecondi / 60 + ":" + String.format("%02d", durataSecondi % 60);		
		return durata;
	}
	
	//Metodi astratti per la classe astratta. Quindi tutte le classi che ereditano (sottoclassi) saranno obbligate ad implementare questo metodo
	public abstract String descrizione();
	public abstract String tipo();

	
	//Questo metodo arriva dall'interfaccia "Riproducibile"
	@Override
	public String riproduci() {
		return "Stai riproducendo: " + titolo;
	}

	@Override
	public int compareTo(Brano altroBrano) {
		if(this.titolo.equals(altroBrano.titolo)) {
			if(this.durataSecondi == altroBrano.durataSecondi) {
				return 0;
			}
		}
		return 1;
	}

	@Override
	public String toString() {
		return "Brano [id=" + id + ", titolo=" + titolo + ", durata=" + durataFormattata() + "]";
	}
	
	
	
	
	
}
