package String;

public class Frequencyofeachstring {

	public static void main(String[] args) {
		String[] a={"apple","madam","banana","orange","apple","level"};
        boolean[] visited=new boolean[a.length];
        for(int i=0;i<a.length;i++) {
            if(visited[i])
                continue;
            int count=1;
            for(int j=i+1;j<a.length;j++) {
                if(a[i].equals(a[j])) {
                    count++;
                    visited[j]=true;
                }
            }
            System.out.println(a[i]+" = "+count);
        }

	}

}
