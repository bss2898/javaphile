import java.util.*;

class ThreeSumTP{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int [] arr=new int[n];
		System.out.println("Enter array of size:"+n);
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter target element");
		int tar=sc.nextInt();
		check(arr,n,tar);
		
		
	}
	
	public static void check(int arr[],int n,int tar){
			int flag=0;
			
			Arrays.sort(arr);
			ArrayList<ArrayList<Integer>> al=new ArrayList<>();
			for(int i=0;i<n-2;i++){
				int l=i+1;
				int r=n-1;
				while(l<r){
					int sum=arr[i]+arr[l]+arr[r];
					if(sum==tar){
						flag=1;
						l++;r--;
					}
					else if(sum<tar)
						l++;
					else 
						r--;
					
				}
			}
		/*for(int i=0;i<al.size();i++){
			for(int j=0;j<3;j++)
				System.out.print(al.get(i).get(j)+" ");
				System.out.println();
		}*/
		if(flag==0)
			System.out.println("Not threeSum");
		else 
			System.out.println("Is ThreeSum");
		
		
	}
}