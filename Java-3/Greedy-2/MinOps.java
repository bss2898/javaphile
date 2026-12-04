import java.util.*;

class MinOps{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the N");
		int N=sc.nextInt();
		if(N==0){
			System.out.println("0");
			return;
		}
		int ops=doopers(N,0);
		System.out.println("Maximum operations are:"+ops);
	}
	static int doopers(int N,int c){
		if(N==1)
			return c+1;
		if(N%2==0)
			return doopers(N/2,c+1);
		else 
			return doopers(N-1,c+1);
	}
}

