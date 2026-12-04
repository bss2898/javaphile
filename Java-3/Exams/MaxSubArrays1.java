import java.util.Scanner;
class MaxSubArrays1{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of elements");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter K");
		int k=sc.nextInt();
		int max=findMax(arr,n);
		int len=findSub(arr,max,k);
		System.out.println("\nMax subarrays="+len);
	}
	static int findMax(int arr[],int n){
		int res=-1;
		for(int x:arr){
			if(res<x)
				res=x;
		}
		return res;
	}
	static int findSub(int arr[],int max,int k){
		int count=0;