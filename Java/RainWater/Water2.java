import java.util.*;

class Water2{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of blocks:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter blocks with fixed width of 1:");
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		int[] lmax=new int[n];
		lmax[0]=arr[0];
		int[] rmax=new int[n];
		rmax[n-1]=arr[n-1];
		
		int res=0;
		for(int i=1;i<n;i++){
			int x=Math.max(lmax[i-1],arr[i]);
			lmax[i]=x;
		}
		
		for(int i=n-2;i>=0;i--){
			int x=Math.max(rmax[i+1],arr[i]);
			rmax[i]=x;
		}
		for(int i=0;i<n;i++){
			int x=Math.min(lmax[i],rmax[i]);
			res=res+(x-arr[i]);
		}
		
		System.out.println("Water Stored:"+res);
	}
}