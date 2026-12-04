import java.util.*;

public class EarlyFriends {
    int par[];
    int size[];
    int n;
    int count;
    public EarlyFriends(int n){
        this.n=n;
        this.count=n;
        par=new int[n];
        for(int i=0;i<n;i++){
            par[i]=i;
        }
        size=new int[n];
        for(int i=0;i<n;i++)
            size[i]=1;

    }
    void union(int i,int j){
        int i1=find(i);
        int i2=find(j);
        if(i1==i2)
            return;
        par[i1]=i2;
        count--;
        size[i2]=size[i1]+size[i2];
    }

    int getSize(int x){
        if(x==par[x])
            return size[x];
        return getSize(par[x]);
    }
    
    int find(int i){
        if(par[i]==i)
            return i;
        return find(par[i]);
    }
    void findETime(int [][]arr,int n,int conns){
        boolean found=false;
        for(int i=0;i<conns;i++){
            int x=arr[i][0];
            int y=arr[i][1];
            if(x!=par[y]&&y!=par[x]){
                union(x,y);
            }
            if(count==0){
                System.out.println("Earliest time:"+arr[i][2]);
                found=true;
            }
        }
        if(!found)
        System.out.println("Everyone cannot become friends");
    }

    // void show(){
    //     for(int i=0;i<n;i++){
    //         System.out.print(par[i]+" ");
    //     }
    // }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int conns=sc.nextInt();
        EarlyFriends frnds=new EarlyFriends(n);
        //frnds.getSize(0);
        int arr[][]=new int[conns][3];
        System.out.println("Enter relations :");
        for(int i=0;i<conns;i++){
            arr[i][0]=sc.nextInt();
            arr[i][1]=sc.nextInt();
            arr[i][2]=sc.nextInt();
        }   
        Arrays.sort(arr,(x,y)->x[2]-y[2]);
        frnds.findETime(arr,n,conns);
        // for(int i=0;i<conns;i++){
        //     System.out.println(arr[i][0]+" "+
        //     arr[i][1]+" "+ arr[i][2]);
        // }  
    }
}
