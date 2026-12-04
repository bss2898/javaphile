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
		int arr1[]=check(arr,n,tar);
		System.out.println(arr1[0]+" "+arr1[1]);
	}
	
	public static int[] check(int arr[],int n,int tar){
		int[][] a=new int[n][2];
		for(int i=0;i<n;i++){
			a[i][0]=arr[i];
			a[i][1]=i;
		}
		Arrays.sort(a,(x,y)->x[0]-y[0]);
		int i=0,j=n-1;
		while(i<j){
			if(a[i][0]+a[j][0]==tar)
				return new int[]{a[i][1],a[j][1]};
			else if(a[i][0]+a[j][0]<tar)
				i++;
			else
				j--;
		}
		return new int[]{-1,-1};
	}
}
