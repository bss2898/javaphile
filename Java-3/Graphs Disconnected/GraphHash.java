import java.util.*;
public class GraphHash {
    HashMap<Integer,List<Integer>> GMap;
    int n;
    public GraphHash(int n){
        GMap=new HashMap<>();
        this.n=n;
        for(int i=0;i<n;i++){
            GMap.put(i,new ArrayList<>());
        }
    }
    void addEdge(int u,int v){
        GMap.get(u).add(v);
        GMap.get(v).add(u);
    }

    void dfs1rec(){
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs1(i,vis);
            }
        }
    }
    void dfs1recst(int st){
        boolean vis[]=new boolean[n];
        dfs1(st,vis);
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs1(i,vis);
            }
        }
    }

    void dfs1(int start,boolean visited[]){
        visited[start]=true;
        System.out.print(start+" ");
        for(int x:GMap.get(start)){
            if(!visited[x]){
                dfs1(x,visited);
            }
        }
    }
    void dfs3itr(){
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs2(i,vis);
            }
        }
    }
    void dfs4itrst(int start){
        boolean vis[]=new boolean[n];
        dfs2(start,vis);
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs2(i,vis);
            }
        }
    }
    void dfs2(int start,boolean visited[]){
        Stack<Integer> st=new Stack<>();
        st.push(start);
        while(!st.isEmpty()){
            int curr=st.pop();
            if(!visited[curr]){
                visited[curr]=true;
                System.out.print(curr+" ");
                List<Integer> neighbors=GMap.get(curr);
                for(int i=neighbors.size()-1;i>=0;i--){
                    int x=neighbors.get(i);
                    if(!visited[x]){
                        st.push(x);
                    }
                }
            }
        }
    }
    void display(){
        int row=0;

        for(int x:GMap.keySet()){
            System.out.print(row+ ":");
            row++;
            for(int ele:GMap.get(x)){
                System.out.print(ele+" ");
            }            
            System.out.println();
        }
    }
}