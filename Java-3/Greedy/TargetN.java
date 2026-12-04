import java.util.*;

class TargetN{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		/*System.out.println("Enter 1st Array size and array:");
		int m=sc.nextInt();
		int arr[]=new int[m];
		
		for(int i=0;i<m;i++)
		arr[i]=sc.nextInt();
		*/
		System.out.println("Enter Amount:");
		int tar=sc.nextInt();
		/*System.out.println("Enter 2nd Array size and array:");
		int n=sc.nextInt();
		int arr2[]=new int[n];
		
		for(int i=0;i<n;i++)
		arr2[i]=sc.nextInt();*/
		find(tar);
		
	}
	
	/*public static int find(int[] A,int[] B){
        int ops=0;
        for(int i=0;i<A.length;i++){
            ops+=Math.abs(A[i]-B[i]);
        }
        System.out.println(ops);
        return ops;
    }*/
	
	/*static int find(int[] arr) {
        Arrays.sort(arr);
        int n=arr.length;
        int mid=arr[n/2];
        int ops=0;
        for(int x:arr)
            ops+=Math.abs(x-mid);
        System.out.println(ops);
		return 0;
    }
	*/

    /*static int find(int[] arr,int T){
        Arrays.sort(arr);
        int sum=0,count=0;
        for(int x:arr){
            if(sum+x<=T){
                sum+=x;
                count++;
            } else break;
        }
		System.out.println(count);
        return count;
    }*/
	
	/*static int find(int[] arr){
        Arrays.sort(arr);
        int n=arr.length;
        int p1=arr[n-1]*arr[n-2]*arr[n-3];
        int p2=arr[0]*arr[1]*arr[n-1];
        System.out.println(Math.max(p1,p2));
		return Math.max(p1,p2);
    }*/

	static void find(int n){
        int[] den={2000,500,200,100,50,20,10,5,2,1};
        for(int x:den){
            if(n>=x){
                int cnt=n/x;
                System.out.println(x+" : "+cnt);
                n%=x;
            }
        }
    }
}