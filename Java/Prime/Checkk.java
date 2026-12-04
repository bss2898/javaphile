import java.util.*;
class Glass{
	public static boolean isPrime(int n){
		int c=0;
		for(int i=1;i<=n;i++){
				if(n%i==0)
					c++;
		}
		if(c==2)
			return true;
		else 
			return false;
	}
	public static void findPrimes(int n){
			for(int i=2;i<=n;i++){
					if(isPrime(i))
						System.out.println(i);
			}
	}
}
class Checkk{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check:");
		int a=sc.nextInt();
		Glass.findPrimes(a);
	}
}