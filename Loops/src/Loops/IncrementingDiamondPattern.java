package Loops;

public class IncrementingDiamondPattern {

	public static void main(String[] args) {
		 for(int i = 1; i <= 4; i++) {
	            for(int j = 1; j <= i; j++) {
	                System.out.print(i + 1);
	            }
	            System.out.println();
	        }

	        for(int i = 4; i >= 1; i--) {
	            for(int j = 1; j <= i; j++) {
	                System.out.print(i + 1);
	            }
	            System.out.println();
	        }
		// TODO Auto-generated method stub

	}

}
