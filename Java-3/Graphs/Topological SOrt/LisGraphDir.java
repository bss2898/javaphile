import java.util.*;

public class LisGraphDir{
    List<ArrayList<Integer>> lis;
    int n;
    public LisGraphDir(int n){
        lis=new ArrayList<>();
        this.n=n;
        for(int i=0;i<n;i++){
            lis.add(new ArrayList<>());
        }
    }

    void addEdge(int u,int v){
        lis.get(u).add(v);
        //lis.get(v).add(u);
    }
    void topoBFS(){
        int ind[]=new int[n];
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int x:lis.get(i)){
                ind[x]++;
            }
        }
        for(int i=0;i<n;i++){
            if(ind[i]==0){
                    q.add(i);
            }
        }
        System.out.println("Topo sort with bfs:");
        while(!q.isEmpty()){
            int x1=q.poll();
            System.out.print(x1 + " ");
            for(int x:lis.get(x1)){
                ind[x]--;
                if(ind[x]==0){
                    q.add(x);
                }
            }
        }
        System.out.println();
    }

    void topoDFS(){
        boolean vis[]=new boolean[n];
        Stack<Integer> st=new Stack<>();
        List<Integer> res=new ArrayList<>();

        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(lis,vis,i,st);
            }
        }
        System.out.println("THE topological sort is:");
        while(!st.isEmpty()){
            res.add(st.pop());
        }
        for(int t:res){
            System.out.println(t+" ");
        }
    }

    void dfs(List<ArrayList<Integer>> lis,boolean vis[],int i,Stack<Integer> st){
        vis[i]=true;
        for(int x:lis.get(i)){
            if(!vis[x]){
                dfs(lis,vis,x,st);
            }
        }
        st.push(i);
    }

    void display(){
        int edge=0;
        for(List<Integer> ls:lis){
            System.out.println();
            System.out.print(edge+":");
            for(int i:ls){
                System.out.print(i+" ");
            }
            edge++;
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        LisGraphDir G=new LisGraphDir(n);

        while(true){
            System.out.println("enter -1 to exit or any other to insert edge");
            int choice=sc.nextInt();
            if(choice==-1)
                break;
            int u=sc.nextInt();
            int v=sc.nextInt();
            G.addEdge(u,v);
        }

        G.display();
        System.out.println();

        G.topoBFS();

    }
}
