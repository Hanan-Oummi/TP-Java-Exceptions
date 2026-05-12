package Partie4;

public class MainPartie4 {
	public static void main(String[] args) {
		double[] transactions = {100, 200, 300};
		
		try {
			double t = Transaction.lireTransaction(transactions, 5);
			
			System.out.println(t);
			
		} catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Indice invalide");
			
		} catch(NullPointerException e) {
			System.out.println("tableau null");
		}
	}

}
