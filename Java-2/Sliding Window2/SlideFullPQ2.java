import java.util.*;
class SlideFullPQ2{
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
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<k;i++)
            pq.offer(a[i]);
        int maxOverall=pq.peek();
        for(int i=k;i<n;i++){
            pq.remove(a[i-k]);
            pq.offer(a[i]);
            if(pq.peek()<maxOverall)
                maxOverall=pq.peek();
        }
        System.out.print(maxOverall);
    }
}
