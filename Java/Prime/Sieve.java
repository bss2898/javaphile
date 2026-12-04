import java.util.*;
class Glass{
	public static void give(int n){
		boolean P[]=new boolean[n+1];
		Arrays.fill(P,true);
		
		P[0]=false;
		P[1]=false;
		for(int i=2;i<=n;i++){
				if(P[i]){
						for(int j=i*i;j<=n;j=j+i)
							P[j]=false;
				}
		}
		for(int i=2;i<=n;i++){
					if(P[i])
						System.out.println(i);
			}
		
	}
	
}
class Sieve{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check:");
		int a=sc.nextInt();
		Glass.give(a);
	}
}