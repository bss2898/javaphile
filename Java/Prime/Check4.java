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
}
class Check4{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check:");
		int a=sc.nextInt();
		
			System.out.print(Glass.give(a));

	}
}