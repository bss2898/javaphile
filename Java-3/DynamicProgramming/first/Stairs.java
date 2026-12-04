import java.util.*;	

class Stairs{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Nth stair");
		int n=sc.nextInt();
		int ans=steps(n);
		System.out.println("To reach Nth stair possible steps are="+ans); 
	}
	static int steps(int n){
		if(n==0)
			return 0;
		if(n==1)
			return 1;
		else if(n==2)
			return 2;
		else 
			return steps(n-1)+steps(n-2);
	}
}