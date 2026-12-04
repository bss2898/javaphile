import java.util.Scanner;
import java.util.Arrays;

public class Main{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();

		for(int i=0;i<t;i++){
			int n=sc.nextInt();
			int arr[]=new int[n];

			for(int j=0;j<n;j++){
				arr[j]=sc.nextInt();
			}

			find(arr,n);
		}
	}

	static void find(int arr[],int n){
		Arrays.sort(arr);

		if(n==2){
			System.out.println(arr[1]+" "+arr[0]);
			return;
		}

		for(int i=0;i<n-2;i++){
			if(arr[i]!=arr[0]){
				System.out.println("-1");
				return;
			}
		}

		System.out.println(arr[n-1]+" "+arr[n-2]);
	}
}