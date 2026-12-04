import java.util.*;

class TwoSumBS{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int flag=0;
		int[][] arr=new int[n][2];
		System.out.println("Enter array of size "+n);
		for(int i=0;i<n;i++){
			arr[i][0]=sc.nextInt(); 
			arr[i][1]=i;            
		}
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		Arrays.sort(arr,(a,b)->a[0]-b[0]);
		for(int i=0;i<n;i++){
			if(BSrch(arr,tar-arr[i][0],i)){
				System.out.println("Is TwoSum");
				flag=1;
				break;
			}
		}
		if(flag==0)
			System.out.println("Not Two Sum");
	}
	
	static int idx=-1;
	public static boolean BSrch(int arr[][],int n,int skip){
		int l=0;
		int r=arr.length-1;
		while(l<=r){
			int m=(l+r)/2;
			if(arr[m][0]==n&&m!=skip){
				idx=arr[m][1];
				return true;
			}
			else if(arr[m][0]<n)
				l=m+1;
			else 
				r=m-1;
		}
		return false;
	}
}
