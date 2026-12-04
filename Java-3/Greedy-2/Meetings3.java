import java.util.*;

class Meetings3{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of meetings");
        int n=sc.nextInt();
        System.out.println("Enter start and finish times");
        int start[]=new int[n];
        int fin[]=new int[n];
        for(int i=0;i<n;i++){
            start[i]=sc.nextInt();
            fin[i]=sc.nextInt();
        }
        maxMeet(start,fin,n);
    }
    public static void maxMeet(int start[],int fin[],int n){
        PriorityQueue<Meeting> pq=new PriorityQueue<>((x,y)->x.ftime-y.ftime);
        for(int i=0;i<n;i++)
            pq.add(new Meeting(start[i],fin[i]));
        int ans=0,ftime=-1;
        while(!pq.isEmpty()){
            Meeting z=pq.poll();
            if(z.stime>ftime){
                ans++;
                ftime=z.ftime;
            }
        }
        System.out.println("Maximum meetings that can be conducted:"+ans);
    }
}
class Meeting{
    int stime,ftime;
    Meeting(int stime,int ftime){
        this.stime=stime;
        this.ftime=ftime;
    }
}
