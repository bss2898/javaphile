import java.util.*;

class Water{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of blocks:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter blocks with fixed width of 1:");
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		
		int res=0;
		int lmax=arr[0];
		int rmax=arr[n-1];
		int l=1,r=n-2;
		
		while(l<=r){
            if(arr[l]<=arr[r]){
                lmax=Math.max(lmax,arr[l]);
				res=res+Math.max(0,lmax-arr[l]);
				l++;
            } 
			else{
				rmax=Math.max(rmax,arr[r]);
				res=res+Math.max(0,rmax-arr[r]);
				r--;
            }
        }
		System.out.println("Water Stored:"+res);
	}
}