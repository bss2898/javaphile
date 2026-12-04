import java.util.*;

class Meetings1{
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
        PriorityQueue<int[]> pq=new PriorityQueue<>((x,y)->x[1]-y[1]);
        for(int i=0;i<n;i++)
            pq.add(new int[]{start[i],fin[i]});
        int ans=0,ftime=-1;
        while(!pq.isEmpty()){
            int z[]=pq.poll();
            if(z[0]>ftime){
                ans++;
                ftime=z[1];
            }
        }
        System.out.println("Maximum meetings that can be conducted:"+ans);
    }
}
