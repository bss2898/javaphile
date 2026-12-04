import java.util.*;

class Fibonacci2{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int ans=fib(n);
		System.out.println(n+"th fibonacci is="+ans); 
	}
	static int fib(int n){
		if(n==0)
			return 0;
		int res[]=new int[n+1];
		res[0]=0;
		res[1]=1;
		for(int i=2;i<=n;i++){
			res[i]=res[i-1]+res[i-2];
		}
		return res[n];
		
	}
}
