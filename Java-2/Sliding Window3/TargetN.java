import java.util.*;

class TargetN{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array size and array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		for(int i=0;i<n;i++)
		arr[i]=sc.nextInt();
		System.out.println("Enter Target 'N' ");
		int tar=sc.nextInt();
		find(arr,tar);
		
	}
	
	/*public static void find(int[] arr,int k){
    int n=arr.length;
    int count=0;
    for(int i=0;i<n;i++){
        long prod=1;
        for(int j=i;j<n;j++){
            prod*=arr[j];
            if(prod<k) count++;
            else break;
        }
    }
    System.out.println(count);
}*/
	
	public static void find(int[] arr,int k){
    if(k<=1){
        System.out.println(0);
        return;
    }
    int l=0;
    long prod=1;
    int count=0;
    for(int r=0;r<arr.length;r++){
        prod*=arr[r];
        while(prod>=k){
            prod/=arr[l];
            l++;
        }
        count+=r-l+1;
    }
    System.out.println(count);
}

	
}