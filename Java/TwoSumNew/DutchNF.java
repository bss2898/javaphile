import java.util.*;

class DutchNF{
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
		int m=0;
		int l=0;
		int h=n-1;
		while(m<=h){
			if(a[m]==0){
			    int t=a[m];
				a[m]=a[l];
				a[l]=t;
				l++;m++;
			}
			else if(a[m]==1)
				m++;
			else{
				int t=a[h];
				a[h]=a[m];
				a[m]=t;
				h--;
			}
		}
		
		
		for(int i=0;i<n;i++)
			System.out.print(a[i]+" ");
	}
}