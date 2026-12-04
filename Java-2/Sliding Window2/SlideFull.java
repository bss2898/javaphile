import java.util.*;
class SlideFull{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        if(k>n)return;
		int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
		
		maxele(a,n,k);
		
	}
	static void maxele(int a[],int n,int k){
		int res=a[0];
		
		for(int i=0;i<=n-k;i++){
			//int max=a[i];
			int min=a[i];
			for(int j=i+1;j<i+k;j++){
				if(a[j]<min)
					min=a[j];
				//if(a[j]<min)
					//min=a[j];
			}
			if(res>min)
			res=min;
		}
		/*for(int []x:res)
			for(int y:x)
			System.out.print(y+" ");*/
		
			System.out.print(res+" ");
		
	}
}