import java.util.*;
class Glass{
	public static boolean give(int n){
		if(n<=1)
			return false;
		for(int i=2;i*i<=n;i++){
			if(n%i==0)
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
class Hello3{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check:");
		int a=sc.nextInt();
		Glass.findPrimes(a);
	}
}