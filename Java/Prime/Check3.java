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
}
class Check3{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check:");
		int a=sc.nextInt();
		
			System.out.print(Glass.give(a));

	}
}