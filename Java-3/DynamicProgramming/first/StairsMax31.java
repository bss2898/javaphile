import java.util.*;	

class StairsMax31{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Nth stair");
		int n=sc.nextInt();
		int ans=steps(n);
		System.out.println("To reach Nth stair possible steps are="+ans); 
	}
	static int steps(int n){
		if(n==1)
			return 1;
		else if(n==2)
			return 2;
		else if(n==3)
			return 4;
		else 
			return steps(n-1)+steps(n-2)+steps(n-3);
	}
}