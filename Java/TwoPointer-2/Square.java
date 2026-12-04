import java.util.*;

class Square{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size:");
		int n=sc.nextInt();
		System.out.println("Enter array");
		int []arr=new int[n];
		int []res=new int[n];

		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		for(int i=0;i<n;i++)
			res[i]=arr[i]*arr[i];
		Arrays.sort(res);
		for(int i=0;i<n;i++)
			System.out.print(res[i]+" ");
	}

}