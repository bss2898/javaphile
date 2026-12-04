import java.util.*;	

class Stairs2{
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
		int f[]=new int[n];
		f[0]=1;
		f[1]=2;
		for(int i=3;i<n;i++){
			f[i]=f[i-1]-f[i-2];
		}
		return f[n];
	}
}