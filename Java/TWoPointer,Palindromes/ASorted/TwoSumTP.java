import java.util.*;

class TwoSumTP{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter sorted array of size "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		if(check(arr,n,tar))
		System.out.println("Two Sum");
		else
			System.out.println("Not two sum");
	}
	
	public static boolean check(int arr[],int n,int tar){
		int i=0,j=n-1;
		while(i<j){
			if(arr[i]+arr[j]==tar)
				return true;
			else if(arr[i]+arr[j]<tar)
				i++;
			else
				j--;
		}
		return false;
	}
}
