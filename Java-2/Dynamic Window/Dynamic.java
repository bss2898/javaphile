import java.util.*;

class Dynamic{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int k=sc.nextInt();
		if(k>n)return;
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
		firstNeg(a,n,k);
	}
	static void firstNeg(int a[],int n){
		
	}
}
