import java.util.*;

class Platforms3{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int dep[]=new int[n];

        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        for(int i=0;i<n;i++)
            dep[i]=sc.nextInt();

        int res=find(n,arr,dep);
        System.out.println("Max platforms are:"+res);
    }

    static int find(int n,int arr[],int dep[]){
    PriorityQueue<int[]> pq=new PriorityQueue<>(
        (a,b)->{
            if(a[0]==b[0]) return a[1]-b[1];
            return a[0]-b[0];
        }
    );

    for(int i=0;i<n;i++){
        pq.add(new int[]{arr[i],1});   
        pq.add(new int[]{dep[i],-1});  
    }

    int c=0,res=0;

    while(!pq.isEmpty()){
        int[] e=pq.poll();
        c+=e[1];
        res=Math.max(res,c);
    }

    return res;
}

}
