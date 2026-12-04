import java.util.*;

class ThreeSum{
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
		check(arr,n,tar);
		
		
	}
	
	public static void check(int arr[],int n,int tar){
			int flag=0;
			System.out.println("Pairs are");
			for(int i=0;i<n;i++){
				for(int j=i+1;j<n;j++){
					int sum=arr[i]+arr[j];
					if(sum<=tar){
						for(int k=j+1;j<n;j++){
							if(sum==arr[i]+arr[j]+arr[k]){
								flag=1;
								break;
							}
						}
					}
			}
		}
		if(flag==0)
		System.out.println("Not twosum");
		else
		System.out.println("No. of pairs are:"+flag);
	}
}