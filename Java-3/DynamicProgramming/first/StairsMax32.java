import java.util.*;	

class StairsMax32{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Nth stair");
		int n=sc.nextInt();
		int ans=stepsM(n);
		System.out.println("To reach Nth stair possible steps are="+ans); 
	}
	static int stepsM(int n){
		int steps[]=new int[n];
		if(n==1)
			return 1;
		if(n==2)
			return 2;
		if(n==3)
			return 4;
		steps[0]=1;
		steps[1]=2;
		steps[2]=4;
		for(int i=3;i<n;i++){
			steps[i]=steps[i-1]+steps[i-2]+steps[i-3];
		}
		return steps[n-1];
		
	}
}