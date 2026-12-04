import java.util.*;

class Count012{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int flag=0;
		int [] arr=new int[n];
		System.out.println("Enter array of size(0,1&2 only) "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		sort(arr,n);
		
	}
	public static void sort(int a[],int n){
		int c1=0;
		int c2=0;
		int len=a.length-1;
		for(int i=0;i<len+1;i++){
			if(a[i]==0)
				c1++;
			if(a[i]==1)
				c2++;
		}
		for(int i=0;i<c1;i++)
			a[i]=0;
		for(int i=c1;i<c1+c2;i++)
			a[i]=1;
		for(int i=c2+c1;i<len+1;i++)
			a[i]=2;
		for(int i=0;i<n;i++)
			System.out.print(a[i]+" ");
	}
}