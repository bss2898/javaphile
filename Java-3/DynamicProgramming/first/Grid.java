import java.util.*;	

class Grid{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter grid size");
		int m=sc.nextInt();
		int n=sc.nextInt();
		int ans=travel(m,n);
		System.out.println("To reach bottom right cell possible steps are="+ans); 
	}
	//For right diagonal also
	static int travel(int m,int n){
		if(m==0||n==0)
			return 0;
		else if(m==1||n==1)
			return 1;
		return travel(m-1,n)+travel(m,n-1)+travel(m-1,n-1);
		
	}
}