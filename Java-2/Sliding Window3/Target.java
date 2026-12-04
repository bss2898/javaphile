import java.util.*;

class Target{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array size and array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		for(int i=0;i<n;i++)
		arr[i]=sc.nextInt();
		System.out.println("Enter Target");
		int tar=sc.nextInt();
		int x=find(arr,tar);
		System.out.println(x);
	}
	
	/*public static int find(int[] arr,int target){
    int n=arr.length;
    int count=0;
    for(int i=0;i<n;i++){
        int sum=0;
        for(int j=i;j<n;j++){
            sum+=arr[j];
            if(sum==target)count++;
        }
    }
    return count;
	}*/

	public static int find(int[] arr,int target){
    HashMap<Integer,Integer> map=new HashMap<>();
    map.put(0,1);
    int sum=0,count=0;
    for(int x:arr){
        sum+=x;
        if(map.containsKey(sum-target))
            count+=map.get(sum-target);
        map.put(sum,map.getOrDefault(sum,0)+1);
    }
    return count;
	}

}