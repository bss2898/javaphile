import java.util.*;
class DSUCycle{
    int par[];
    int n;
    ArrayList<ArrayList<Integer>> al;
    DSUCycle(int n){
        this.n=n;
        par=new int[n];
        for(int i=0;i<n;i++)
            par[i]=i;
        al=new ArrayList<>();
        for(int i=0;i<n;i++)
            al.add(new ArrayList<>());
    }
    int find(int x){
        if(par[x]==x)
            return x;
        return par[x]=find(par[x]);
    }
    void addEdge(int x,int y){
        al.get(x).add(y);
        al.get(y).add(x);
    }
    void union(int x,int y){
        int x1=find(x);
        int y1=find(y);
        //addEdge(x,y);
        if(x1!=y1){
            par[x1]=y1;
        }
    }
    boolean findCycle(){
        DSUCycle dsu=new DSUCycle(n);
        for(int i=0;i<n;i++){
            for(int x:al.get(i)){
                int x1=dsu.find(i);
                int x2=dsu.find(x);
                if(x1==x2)
                return true;
                dsu.union(x1,x2);
            }
        }
        return false;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        DSUCycle G=new DSUCycle(n);
        while(true){
            System.out.println("enter -1 to exit or any other to insert edge");
            int ch=sc.nextInt();
            if(ch==-1)
                break;
            int u=sc.nextInt();
            int v=sc.nextInt();
            G.addEdge(u,v);
        }
        boolean res31=G.findCycle();
        if(res31){
            System.out.println("Cycle present");
        }
        else
            System.out.println("No cycle is present");

    }
}