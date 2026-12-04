import java.util.*;
class Glass{
	public static boolean give(int n){
		if(n<=1)
			return false;
		if(n==2||n==3)
			return true;
		if(n%2==0||n%3==0)
			return false;
		for(int i=5;i*i<=n;i=i+6){
			if(n%i==0||n%(i+2)==0)
				return false;
		}
			return true;
		
	}
	public static void findPrimes(int n){
			for(int i=2;i<=n;i++){
					if(give(i))
						System.out.println(i);
			}
	}
}
class Hello4{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check:");
		int a=sc.nextInt();
		Glass.findPrimes(a);
	}
}