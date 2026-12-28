package Methods;

public class ParameterPassing {
	static void change(int x) {
		x=50;
		
	}
	static void inc(int y) {
		y++;
		y++;
		System.out.println(y);
	}

	public static void main(String[] args) {
		int a=10;
		change(a);
		System.out.println(a);
		int b=70,c=15;
		inc(c);
		System.out.println(b);
		// TODO Auto-generated method stub

	}

}
