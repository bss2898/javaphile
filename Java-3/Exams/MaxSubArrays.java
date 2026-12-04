
import java.util.Scanner;
class MaxSubArrays{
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
		int freq=findFreq(arr,max);
		if(freq>=k){
			count++;
		}
		if(arr.length>0){//check for other length>1 length==1? cases!!
			int arr1[]=new int[arr.length-1];
			int arr2[]=new int[arr.length-1];
			for(int i=0;i<arr.length-1;i++)
				arr1[i]=arr[i];
			for(int i=1;i<arr.length;i++)
				arr2[i-1]=arr[i];
			count=count+findSub(arr1,max,k)+findSub(arr2,max,k);
		}
		return count;
	}
	static int findFreq(int arr[],int max){
		int c=0;
		for(int x:arr){
			if(x==max)
				c++;
		}
		return c;
	}
}



