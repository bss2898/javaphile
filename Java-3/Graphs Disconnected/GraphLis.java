import  java.util.*;
public class GraphLis{
    List<ArrayList<Integer>> lis;
    int n;
    public GraphLis(int n){
        this.n=n;
        lis=new ArrayList<>();
        for(int i=0;i<n;i++){
            lis.add(new ArrayList<>());
        }
    }
    void addEdge(int u,int v){
        lis.get(u).add(v);
        lis.get(v).add(u);
    }
    //dfs for disconnected graphs
    void dfs1rec(){
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs1(i,vis);
            }
        }
    }

    void dfs2recst(int st,boolean vis[]){
        dfs1(st,vis);
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs1(i,vis);
            }
        }
    }
    
    void countConnects(){
        int start=0;
        boolean visited[]=new boolean[n];
        int c=dfsconn(start,visited);
        System.out.println();
        if(c==n){
            System.out.println("Graph is fully connected");
        }
        else{
            System.out.println("Graph has components");
        }
    }

    int dfsconn(int start,boolean visited[]){
        visited[start]=true;
        System.out.print(start+" ");
        for(int x:lis.get(start)){
            if(!visited[x]){
                return 1+dfsconn(x,visited);
            }
        }
        return 1;

    }

    void dfs1(int start,boolean visited[]){
        visited[start]=true;
        System.out.print(start+" ");
        for(int x:lis.get(start)){
            if(!visited[x]){
                dfs1(x,visited);
            }
        }

    }
    
    void dfs3its(){
        boolean visited[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs2(i,visited);
            }
        }
    }

    void dfs4itst(int start){
        boolean visited[]=new boolean[n];
        dfs2(start,visited);
        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs2(i,visited);
            }
        }
    }

    void dfs2(int start,boolean visited[]){
        Stack<Integer> st=new Stack<>();
        st.push(start);
        System.out.println();
        while(!st.isEmpty()){
            int curr=st.pop();
            if(!visited[curr]){
                visited[curr]=true;
                System.out.print(curr+" ");
                List<Integer> temp=lis.get(curr);
                for(int i=temp.size()-1;i>=0;i--){
                    int x=temp.get(i);
                    if(!visited[x]){
                        st.push(x);
                    }
                }
            }
        }
        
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
        System.out.println();
    }
}