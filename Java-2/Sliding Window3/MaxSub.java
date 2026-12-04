import java.util.*;

class MaxSub{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array and array");
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		for(int i=0;i<n;i++)
		arr[i]=sc.nextInt();
		System.out.println("Enter target");
		int tar=sc.nextInt();
		find(arr,tar);
	}
	
	static void find(int[] arr, int target){
        int n = arr.length;
        int maxSum=0;
        int sum=0;
        int start=0;
        int maxStart=0,maxEnd=-1;
		
        for(int end=0; end<n; end++){
            sum += arr[end];

            while(sum > target && start <= end){
                sum -= arr[start];
                start++;
            }

            if(sum <= target && sum > maxSum){
                maxSum = sum;
                maxStart = start;
                maxEnd = end;
            }
        }

        System.out.println("Maximum sum: "+maxSum);
        System.out.print("Subarray: ");
        for(int i=maxStart; i<=maxEnd; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}