import java.util.*;

class TwoSumHSDup{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int flag=0;
		int [] arr=new int[n];
		System.out.println("Enter array of size(can have duplicate elements) "+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		HashC(arr,tar);
		
	}
	
	public static void HashC(int arr[], int tar) {
    HashMap<Integer, Integer> hm=new HashMap<>();
    int flag=0;
    for (int i=0;i<arr.length;i++) {
        int com=tar-arr[i];
        if (hm.containsKey(com)) {
            flag++;
        }

        hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
    }

    if (flag==0)
        System.out.println("No TwoSum");
    else
        System.out.println("No. of pairs are: " + flag);
	}

}