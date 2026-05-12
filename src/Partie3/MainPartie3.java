package Partie3;

public class MainPartie3 {
	public static void main(String[] args) {
		try {
			double m = LectureMontantPropagation.lireMontant("-50");
			System.out.println(m);
			
		} catch(NumberFormatException e) {
			System.out.println("valeur non numérique");
			
		} catch(IllegalArgumentException e) {
			System.out.println("montant négatif");
		}
	}

}
