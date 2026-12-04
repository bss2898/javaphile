import java.util.*;

class Acts3{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of activities");
		int n=sc.nextInt();
		System.out.println("Enter start and finish times");
		int start[]=new int[n];
		int fin[]=new int[n];
		for(int i=0;i<n;i++){
			start[i]=sc.nextInt();
			fin[i]=sc.nextInt();
		}
		maxAct(start,fin,n);
	}
	public static void maxAct(int start[],int fin[],int n){
		Activity a[]=new Activity[n];
		
		PriorityQueue<Activity> pq=new PriorityQueue<>((x,y)->x.ftime-y.ftime);
		for(int i=0;i<n;i++)
			pq.add(new Activity(start[i],fin[i]));
		
		int ans=0,ftime=-1;
		while(!pq.isEmpty()){
			Activity z=pq.poll();
			if(z.stime>ftime){
				ans++;
				ftime=z.ftime;
			}
		}
		
		System.out.println("Max Activities:"+ans);
	}
}
class Activity{
	int stime,ftime;
	Activity(int stime,int ftime){
		this.stime=stime;
		this.ftime=ftime;
	}
}
