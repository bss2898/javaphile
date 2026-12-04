import java.util.*;
class Glass{
	public static boolean give(int n){
		int c=0;
		for(int i=1;i*i<=n;i++){
				if(n%i==0){
					c++;
				if(n/i!=0)
					c++;
			}
		}
		if(c==2)
			return true;
		else 
			return false;
	}
	public static void findPrimes(int n){
			for(int i=2;i<=n;i++){
					if(give(i))
						System.out.println(i);
			}
	}
}
class Hello2{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check:");
		int a=sc.nextInt();
		Glass.findPrimes(a);
	}
}