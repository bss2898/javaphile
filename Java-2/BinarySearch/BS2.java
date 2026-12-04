import java.util.*;

class BS2{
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
		Arrays.sort(arr);
		int found=bsrch(arr,0,n-1,tar);
		if(found!=-1)
			System.out.println("Element is found at "+found);
		else 
			System.out.println("Element is not found");
	}
	public static int bsrch(int a[],int l,int r,int x){
		if(l>r)
			return -1;
		int mid=(l+r)/2;
		if(a[mid]==x)
			return mid;
		if(a[mid]<x)
			return bsrch(a,l+1,r,x);
		return bsrch(a,l,r-1,x);
	}

}




