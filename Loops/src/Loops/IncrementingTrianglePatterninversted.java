package Loops;

public class IncrementingTrianglePatterninversted {

	public static void main(String[] args) {
		for(int i = 1; i <= 4; i++) {
            int num = 1 + (i * (i + 1)) / 2;

            for(int j = 1; j <= i; j++) {
                System.out.print(num);
                num--;
            }
            System.out.println();
        }

        for(int i = 4; i >= 1; i--) {
            int num = 1 + (i * (i + 1)) / 2;

            for(int j = 1; j <= i; j++) {
                System.out.print(num);
                num--;
            }
            System.out.println();
        }
		// TODO Auto-generated method stub

	}

}
