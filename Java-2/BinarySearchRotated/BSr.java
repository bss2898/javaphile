import java.util.Scanner;

public class BSr{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter rotated sorted array");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		boolean found=rotated(arr,n,tar);
		if(!found)
			System.out.println("Element not found");
		else
			System.out.println("Element found");
	}
	static boolean rotated(int arr[],int n,int tar){
		int l=0,r=n-1;
		while(l<=r){
			int mid=(l+r)/2;
			if(arr[mid]==tar)
				return true;
			else if(arr[mid]>=arr[l]){
				if(arr[l]<=tar&&tar<arr[mid])
					r=mid-1;
				else
					l=mid+1;
			}
			else{
				if(arr[mid]<tar&&tar<=arr[r])
					l=mid+1;
				else
					r=mid-1;
					
			}
			
		}
		return false;
	}	
}	
