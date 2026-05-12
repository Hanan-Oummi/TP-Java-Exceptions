package Partie3;

public class LectureMontantPropagation {
	public static double lireMontant(String valeur)
	
	        throws NumberFormatException{
		double montant = Double.parseDouble(valeur);
		
		if(montant < 0) {
			throw new IllegalArgumentException();
		}
		return montant;
	}

}
