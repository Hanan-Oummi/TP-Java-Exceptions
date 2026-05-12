package Partie1;

public class Paiement {
	public static double effectuerPaiement(double montant, double solde) {
		if(montant <= 0) {
			throw new IllegalArgumentException();
		}
		
		if(montant > solde) {
			throw new ArithmeticException();
		}
		
		return solde - montant;
	}

}
