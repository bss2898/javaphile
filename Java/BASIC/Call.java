import java.util.*;
class Lcm{
	public static int find(int a,int b){
	int m=Math.max(a,b);
	int n=Math.min(a,b);
		for(int i=m;i<=m*n;i=i+m){
			if(i%n==0)
			return i;
		}
		return m*n;
	}
}

class Call{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two numbers for LCM:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int res=Lcm.find(a,b);
		System.out.println("LCM="+res);
	}
}