class Auto extends Veicolo{
	private int numeroPosti;
	
	Auto(String targa, String marca, int annoImmatricolazione, double costoGiornaliero, int numeroPosti){
		super(targa, marca, annoImmatricolazione, costoGiornaliero);
		this.numeroPosti = numeroPosti;
	}
	
	@Override
	double calcolaCostoNoleggio(int giorni){
		double costoTotale = 0;
		if(numeroPosti > 5){
			costoTotale = calcolaCostoNoleggio(giorni) + 10;
		}
		costoTotale = calcolaCostoNoleggio(giorni);
		return costoTotale;
	}
	
	
}