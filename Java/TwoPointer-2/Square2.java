import java.util.*;

class Square2{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int n=sc.nextInt();
		System.out.println("Enter array");
		int []a=new int[n];
		int []res=new int[n];
		for(int x=0;x<n;x++)
			a[x]=sc.nextInt();
		int i=0,j=a.length-1;
		int k=a.length-1;
		while(i<=j){
			if(a[i]*a[i]<=a[j]*a[j]){
				res[k--]=a[j]*a[j];
				j--;
			}
			if(a[i]*a[i]>a[j]*a[j]){
				res[k--]=a[i]*a[i];
				i++;
			}
				
		}
		for(int x=0;x<n;x++)
			System.out.print(res[x]+" ");
	}

}