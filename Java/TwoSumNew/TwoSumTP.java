import java.util.*;

class TwoSumTP{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int [] arr=new int[n];
		System.out.println("Enter array of size of distinct "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		Arrays.sort(arr);
		check(arr,n,tar);
		
		
	}
	
	public static void check(int a[],int n,int tar){
		int flag=0;
		int i=0,j=n-1;
		while(i<j){
			if(a[i]+a[j]==tar){
			flag++;
			i++;j--;
			}
			else if(a[i]+a[j]<tar)
				i++;
			else
				j--;
		}
		if(flag==0)
		System.out.println("Not twosum");
		else
		System.out.println("No. of pairs are:"+flag);
	
	}
	
}