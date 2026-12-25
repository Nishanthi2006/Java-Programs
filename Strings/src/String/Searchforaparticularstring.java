package String;

public class Searchforaparticularstring {

	public static void main(String[] args) {
		String[] a={"apple","madam","banana","orange","apple","level"};
        String key="apple";
        boolean found=false;
        for(int i=0;i<a.length;i++) {
            if(a[i].equals(key)) {
                found=true;
                break;
            }
        }
        System.out.println(found?"Found":"Not Found");
	}

}
