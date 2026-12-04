import java.util.*;

public class MST{
    static int par[];

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int v=sc.nextInt();
        int M=new Scanner(System.in).nextInt();

        int edges[][]=new int[M][3];
        for(int i=0;i<M;i++){
            edges[i][0]=sc.nextInt();
            edges[i][1]=sc.nextInt();
            edges[i][2]=sc.nextInt();
        }
        System.out.println("The minimum spanning tree cost:"+kruskal(v,edges));
        int j=0;
        for(int x:par){
            System.out.println(j+++":"+par[x]);
        }
    }
    static int kruskal(int v,int edges[][]){
        par=new int[v];
        for(int i=0;i<v;i++){
            par[i]=i;
        }
        Arrays.sort(edges,(x,y)->x[2]-y[2]);
        int cost=0;
        int count=0;
        for(int i=0;i<edges.length;i++){
            int x=edges[i][0];
            int y=edges[i][1];
            int w=edges[i][2];

            int x1=find(x);
            int y1=find(y);
            if(x1!=y1){
                union(x,y);
                count++;
                cost+=w;
                
            }
            if(count==v-1)
                break;
        }
        return cost;
    }
    static void union(int x,int y){
        int x1=find(x);
        int y1=find(y); 
        if(x1!=y1){
            par[x]=y;
        }
    }
    static int find(int i1){
        if(i1==par[i1]){
            return i1;
        }
        return find(par[i1]);
    }
}
