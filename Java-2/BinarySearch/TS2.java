import java.util.*;

class TS2{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter sorted array of size(can have duplicate elements):"+n);
		for(int i=0;i<n;i++)
			a[i]=sc.nextInt();
		System.out.println("Enter target element:");
		int x=sc.nextInt();
		int res=tsearch(a,0,n-1,x);
		System.out.println(res!=-1?"Element found at index:"+res:"Element not found");
	}

	public static int tsearch(int a[],int l,int r,int x){
		if(l>r) return -1;
		int mid1=l+(r-l)/3;
		int mid2=r-(r-l)/3;
		return (a[mid1]==x)?mid1:
			   (a[mid2]==x)?mid2:
			   (x<a[mid1])?tsearch(a,l,mid1-1,x):
			   (x>a[mid2])?tsearch(a,mid2+1,r,x):
			   tsearch(a,mid1+1,mid2-1,x);
	}
}
