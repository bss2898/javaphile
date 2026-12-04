import java.util.*;

class Increase{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array and array");
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		for(int i=0;i<n;i++)
		arr[i]=sc.nextInt();
		find(arr);
	}
		
	/*static void find(int[] arr){
        int n=arr.length;
        int count=0;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                boolean increasing=true;
                for(int k=i;k<j;k++){
                    if(arr[k]>=arr[k+1]){
                        increasing=false;
                        break;
                    }
                }
                if(increasing) count++;
            }
        }

        System.out.println(count);
    }	
	*/
	
	static void find(int[] arr){
        int n=arr.length;
        int count=0;
        int len=1;

        for(int i=1;i<n;i++){
            if(arr[i]>arr[i-1]){
                len++;
                if(len>=2) count+=len-1; // number of increasing subarrays ending at i
            } else {
                len=1;
            }
        }

        System.out.println(count);
    }
}