import java.util.*;

class TwoSumHS{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int flag=0;
		int [] arr=new int[n];
		System.out.println("Enter array of size(Distinct elements) "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		HashC(arr,tar);
		
	}
	
	public static void HashC(int arr[],int tar){
			HashSet<Integer> hs=new HashSet<>();
			int flag=0;
			for(int i=0;i<arr.length;i++){
				if(hs.contains(tar-arr[i])){
					flag++;
				}
				else
				hs.add(arr[i]);
			}
			if(flag==0)
			System.out.println("Not TwoSum");
			else
			System.out.println("No. of pairs are:"+flag);
	}
}