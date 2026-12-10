package model;

public class Canzone extends Brano{
	
	private String artista;
	private Genere genere;

	//Metodo costruttore
	public Canzone(String titolo, String artista, int durataSecondi, Genere genere) {
		super(titolo, durataSecondi);
		this.artista = artista;
		this.genere = (genere == null) ? Genere.ALTRO: genere;	
	}
	
	public void setArtista(String artista) {this.artista = artista;}
	public void setGenere(Genere genere) {this.genere = genere;}

	@Override
	public String descrizione() {
		
		return "[canzone]: " + getTitolo() + " - " + artista + " - " + genere.getEtichetta();
	}

	@Override
	public String tipo() {return "canzone";}
	
}
