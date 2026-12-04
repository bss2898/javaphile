import java.util.*;

class MaxOfSum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        if(k>n)return;
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
		
		int max=0;
		for(int i=0;i<=n-k;i++){
			int sum=0;
			for(int j=i;j<i+k;j++){
				sum+=a[j];
			}
			if(sum>max)
				max=sum;
		}
		System.out.println("Maximum sum of subarray is: "+max);
		
	}
}