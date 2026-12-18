package Loops;

public class InternalVarsitySquarePattern {

	public static void main(String[] args) {
		 for(int i=1;i<=4;i++) {
	            for(int j=1; j<=3;j++) {
	                if(j==2&&i ==2) {
	                    System.out.print(1);
	                }else if(j==2&&i==3) {
	                    System.out.print(2);
	                }else {
	                    System.out.print(3);
	                }
	            }
	            System.out.println();
	        }
	}

}
