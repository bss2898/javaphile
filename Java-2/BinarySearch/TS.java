import java.util.*;

class TS{
	public static void main(String args[]){	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n = sc.nextInt();
		int [] arr = new int[n];
		System.out.println("Enter sorted array of size (can have duplicate elements): " + n);
		for(int i = 0; i < n; i++)
			arr[i] = sc.nextInt();

		System.out.println("Enter target element:");
		int tar = sc.nextInt();

		int found = tsearch(arr, tar, n);
		System.out.println(found != -1 ? "Element found at index: " + found : "Element not found");
	}

	public static int tsearch(int a[],int x,int n){
		int l=0,r=n-1;

		while(l<=r){
			int mid1=l+(r-l)/3;
			int mid2=r-(r-l)/3;

			if(a[mid1] == x) return mid1;
			else if(a[mid2] == x) return mid2;
			else if(x < a[mid1]) r = mid1 - 1;
			else if(x > a[mid2]) l = mid2 + 1;
			else { l = mid1 + 1; r = mid2 - 1; }
		}

		return -1;
	}
}
