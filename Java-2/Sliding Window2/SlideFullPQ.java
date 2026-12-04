import java.util.*;
class SlideFullPQ{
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
		int res[][]=new int[n-k+1][2];
		
		//PriorityQueue<Integer> pq1=new PriorityQueue<>(Collections.reverseOrder());
		PriorityQueue<Integer> pq=new PriorityQueue<>();
		for(int i=0;i<k;i++){
			pq.offer(a[i]);
			//pq1.offer(a[i]);
		}
		int res1=pq.peek();
		//res[0]=pq.peek();
		//res[0][1]=pq1.peek();
		for(int i=k;i<n;i++){
			int max;
			pq.add(a[i]);
			//pq1.add(a[i]);
			//pq1.remove(a[i-k]);
			pq.remove(a[i-k]);
			max=pq.peek();
			if(max>res1)
				res1=max;
			//res[i-k+1][1]=pq1.peek();
		}
		/*for(int[] x:res){
			System.out.println();
		//for(int y:x)*/
			System.out.print(res1+" ");
		
	}
	
}