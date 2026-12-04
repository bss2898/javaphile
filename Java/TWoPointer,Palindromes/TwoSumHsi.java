import java.util.*;

class TwoSumHSi{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter array of size "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		HashC(arr,tar);
	}
	
	public static void HashC(int arr[],int tar){
		HashMap<Integer,Integer> hm=new HashMap<>();
		for(int i=0;i<arr.length;i++){
			if(hm.containsKey(tar-arr[i])){
				System.out.println(hm.get(tar-arr[i])+" "+i);
				return;
			}
			hm.put(arr[i],i);
		}
		System.out.println("-1 -1");
	}
}
