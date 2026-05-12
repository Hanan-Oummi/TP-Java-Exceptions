package Partie2;

public class LectureMontant {
	public static double lireMontant(String valeur) {
		
		try {
			double montant = Double.parseDouble(valeur);
			
			if(montant < 0) {
				throw new IllegalArgumentException();
			}
			return montant;
		} catch(IllegalArgumentException e) {
			
			System.out.println("montant négatif");
		}
		return -1;
	}

}
