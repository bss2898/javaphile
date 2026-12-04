import java.util.*;	

class Robber{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of houses");
		int n=sc.nextInt();
		System.out.println("Enter money at each house");
		int house[]=new int[n];
		for(int i=0;i<n;i++)
			house[i]=sc.nextInt();
		int max=steal(house,n);
		System.out.println("Maximum money stolen="+max);
	}
	static int steal(int house[],int n){
		if(n==0)
			return house[0];
		if(n==1)
			return house[1];
		if(n==2)
			return Math.max(house[1],house[0]+house[2])
		return Math.max(steal(house[n-2]+house[n]),steal(house[n-1]));
	}
}