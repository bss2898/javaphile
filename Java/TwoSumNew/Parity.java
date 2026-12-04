import java.util.*;

class Parity{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int flag=0;
		int [] arr=new int[n];
		System.out.println("Enter array of size "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		sort(arr,n);
		
	}
	public static void sort(int a[],int n){
		int l=0;
		int r=a.length-1;
		while(l<r){
			if(a[l]%2==0)
				l++;
			if(a[l]%2==1&&a[r]%2==0){
				int t=a[l];
				a[l]=a[r];
				a[r]=t;
				l++;r--;
			}
			if(a[r]%2==1)
				r--;
				
		}
		for(int i=0;i<n;i++)
			System.out.print(a[i]+" ");
	}
}