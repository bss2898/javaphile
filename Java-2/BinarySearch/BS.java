import java.util.*;

class BS{
	public static void main(String args[]){	
	Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int [] arr=new int[n];
		System.out.println("Enter array of size(can have dupicate elements"+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		int found=lsrch(arr,0,tar,n);
		if(found!=-1)
			System.out.println("Element is found at "+found);
		else 
			System.out.println("element not found"); 
	}
	public static int lsrch(int a[],int i,int x,int n){
		int l=0;
		int r=n-1;
		int res=-1;
		while(l<=r){
			int mid=(l+r)/2;
			if(a[mid]==x){
				res=mid;
				l=mid+1;
			}
			else if(a[mid]<x)
				l=mid+1;
			else
				r=mid-1;
		}
		return res;
	}

}








