import java.util.*;

class TwoSumHS{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int flag=0;
		int [] arr=new int[n];
		System.out.println("Enter sorted array of size "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		Arrays.sort(arr);
		HashC(arr,n);
		
	}
	
	public static void HashC(int arr[],int n){
			HashSet<Integer> hs=new HashSet<>();
			for(int i=0;i<n;i++){
				if(hs.contains((-arr[i]))){
					System.out.println("Is Two Sum");
				return;
				}
				else
				hs.add(arr[i]);
			}
			System.out.println("Not TwoSum");
	}
}