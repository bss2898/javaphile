import java.util.*;

class TwoSum{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int [] arr=new int[n];
		System.out.println("Enter sorted array of size "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		check(arr,n,tar);
		
	}

	public static void check(int arr[],int n,int tar){
			int flag=0;
			for(int i=0;i<n;i++){
				for(int j=i;j<n;j++){
					if(arr[i]+arr[j]==tar){
						System.out.println(arr[i]+" "+arr[j]);
						flag=1;
					}
			}
		}
		if(flag==0)
			System.out.println("-1 -1");
	}
}