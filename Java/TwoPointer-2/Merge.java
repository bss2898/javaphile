import java.util.*;

class Merge{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 1st & 2nd array size:");
		int m=sc.nextInt();
		int n=sc.nextInt();
		int arr[]=new int[m];
		int arr1[]=new int[n];
		int Farr[]=new int[m+n];
		System.out.println("Enter sorted array 1:");
		for(int z=0;z<m;z++)
			arr[z]=sc.nextInt();
		System.out.println("Enter sorted array 2:");
		for(int z=0;z<n;z++)
			arr1[z]=sc.nextInt();
		int k=0;
		int i=0,j=0;
		while(i<m&&j<n){
			if(arr[i]<=arr1[j]){
				Farr[k++]=arr[i++];
			}
			else{
				Farr[k++]=arr1[j++];
			}
			
		}
			
		while(i<m) 
			Farr[k++]=arr[i++];
		while(j<n)
			Farr[k++]=arr[j++];  
		for(int z=0;z<m+n;z++)
			System.out.print(Farr[z]+" ");
	}
}


