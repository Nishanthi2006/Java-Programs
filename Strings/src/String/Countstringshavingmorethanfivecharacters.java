package String;

public class Countstringshavingmorethanfivecharacters {

	public static void main(String[] args) {
		String[] a={"apple","madam","banana","orange","apple","level"};
        int count=0;
        for(int i=0;i<a.length;i++) {
            if(a[i].length()>5)
                count++;
        }
        System.out.println("Count: "+ count);
	}

}
