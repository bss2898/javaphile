import java.util.*;

class LS1{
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
		boolean found=lsrch(arr,0,tar,n);
		if(found)
			System.out.println("Element is found");
		else 
			System.out.println("element not found"); 
	}
	public static boolean lsrch(int a[],int i,int x,int n){
			if(i>=n)
				return false;
			if(a[i]==x)
				return true;
			return lsrch(a,i+1,x,n);
	}

}




