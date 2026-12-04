import java.util.*;

class ThreeSum{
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
			System.out.println("Pairs are");
			ArrayList<ArrayList<Integer>> al=new ArrayList<>();
			for(int i=0;i<n;i++){
				for(int j=i+1;j<n;j++){
					int sum=arr[i]+arr[j];
						for(int k=j+1;k<n;k++){
							if(tar==sum+arr[k]){
								ArrayList<Integer> alt=new ArrayList<>();
								alt.add(arr[i]);
								alt.add(arr[j]);
								alt.add(arr[k]);
								flag=1;
								al.add(alt);
							}
						
					}
			}
		}
		for(int i=0;i<al.size();i++){
			for(int j=0;j<3;j++)
				System.out.print(al.get(i).get(j)+" ");
				System.out.println();
		}
		if(flag==0)
			System.out.println("Not threeSum");
		
		
	}
}