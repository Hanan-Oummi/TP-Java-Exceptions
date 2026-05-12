package Partie1;

public class MainPartie1 {
	public static void main(String [] args) {
		try {
			
			double nouveauSolde = Paiement.effectuerPaiement(1200, 1000);
			System.out.println("nouveau solde: " + nouveauSolde);
			
		} catch (IllegalArgumentException e) {
			System.out.println("montant invalide");
			
		} catch (ArithmeticException e) {
			System.out.println("solde insuffisant");
			
		} finally {
			System.out.println("fin de transaction");
		}
	}

}
