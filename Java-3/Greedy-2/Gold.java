import java.util.*;

class Gold{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of gold coins and gold coins");
		int n=sc.nextInt();
		//int bag[]=new int[n];
		PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
		for(int i=0;i<n;i++)
			pq.add(sc.nextInt());
		
		while(pq.size()>1){
			int v1=pq.poll();
			int v2=pq.poll();
			if(v1!=v2){
				pq.add(v1-v2);
			}
				
		}
		if(pq.size()==0)
			System.out.println("0");
		else
			System.out.println(pq.poll());
		
	}
}

