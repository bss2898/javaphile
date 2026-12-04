import java.util.*;

class TwoSumBS{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int flag=0;
		int [] arr=new int[n];
		System.out.println("Enter array of size "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		Arrays.sort(arr);
		for(int i=0;i<arr.length;i++){
			if(BSrch(arr,tar-arr[i],i)){
				System.out.println(arr[i]+" "+(tar-arr[i]));
				flag=1;
				break;
			}
		}
		if(flag==0)
		System.out.println("-1 -1");
		
	}
	
	public static boolean BSrch(int arr[],int n,int idx){
			int l=0;
			int r=arr.length-1;
			while(l<=r){
				int m=(l+r)/2;
				if(arr[m]==n&&m!=idx){
					return true;
				}
				else if(arr[m]<n)
					l=m+1;
				else 
					r=m-1;
			}
			return false;
	}
}