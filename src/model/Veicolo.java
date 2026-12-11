class Veicolo{
	private String targa;
	private String marca;
	private int annoImmatricolazione;
	private double costoGiornaliero;
	
	Veicolo(String targa, String marca,int annoImmatricolazione, int costoImmatricolazione, double costoGiornaliero){
		this.targa = targa;
		this.marca = marca; 
		this.annoImmatricolazione = annoImmatricolazione;
		this.costoGiornaliero = costoGiornaliero; 
	}	
	
	String getTarga(String targa){
		return targa;
	}
	
	String getMarca(String marca){
		return marca;
	}
	
	int getAnnoImmatricolazione(int annoImmatricolazione){
		return annoImmatricolazione;
	}
	
	double getCostoGiornaliero(double costoGiornaliero){
		return costoGiornaliero;
	}
	
	public double calcolaCostoNoleggio(int giorni){
		return costoGiornaliero * giorni;
	}
	
	@Override
	public String toString(){
		return targa + " " + marca + " " + annoImmatricolazione + " " + costoGiornaliero;
	}
}