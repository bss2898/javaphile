import java.util.*;

class Meetings2{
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
        Meeting a[]=new Meeting[n];
        for(int i=0;i<n;i++)
            a[i]=new Meeting(start[i],fin[i]);
        Arrays.sort(a,(x,y)->x.ftime-y.ftime);
        int ans=1,j=0;
        for(int i=1;i<n;i++){
            if(a[i].stime>a[j].ftime){
                ans++;
                j=i;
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
