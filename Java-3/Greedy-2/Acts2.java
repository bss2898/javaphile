import java.util.*;

class Acts2{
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
		
		for(int i=0;i<n;i++)
			a[i]=new Activity(start[i],fin[i]);
		
		Arrays.sort(a,(x,y)->x.ftime-y.ftime);
		int ans=1,j=0;
		for(int i=1;i<n;i++){
			if(a[i].stime>a[j].ftime){
				ans++;
				j=i;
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
