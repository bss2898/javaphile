import java.util.*;

class Meetings{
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
        int meet[][]=new int[n][2];
        for(int i=0;i<n;i++){
            meet[i][0]=start[i];
            meet[i][1]=fin[i];
        }
        Arrays.sort(meet,(x,y)->x[1]-y[1]);
        int ans=1;
        int j=0;
        for(int i=1;i<n;i++){
            if(meet[i][0]>meet[j][1]){
                ans++;
                j=i;
            }
        }
        System.out.println("Maximum meetings that can be conducted:"+ans);
    }
}
