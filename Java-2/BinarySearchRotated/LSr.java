import java.util.Scanner;

public class LSr{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter rotated sorted array");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		int idx = rotated(arr, n);
        System.out.println("Least element is " + idx  );
	}
	static int rotated(int arr[],int n){
		int i=0;
		for(i=0;i<n-1;i++)
			if(arr[i]>arr[i+1])
				return arr[i+1];
		return arr[0];
	}	
}	
