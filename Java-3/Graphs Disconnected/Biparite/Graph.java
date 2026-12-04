import  java.util.*;
public class Graph {
    int M[][],n;
    Graph(int n){
        this.n=n;
        M=new int[n][n];
    }


    void addEdge(int u,int v,int n){
        if(u<0||v<0||u>=n||v>=n)
            return;
        M[u][v]=1;
        M[v][u]=1;
    }
    void display(){
        int edge=0;
        for(int row[]:M){
            System.out.print(edge+"-");
            for(int cell:row){
                System.out.print(cell+" ");
            }
            edge++;
            System.out.println();
        }   
        //System.out.println();
    }

    boolean isBp(){
        int color[]=new int[n];
        for(int i=0;i<n;i++)
            color[i]=-1;
        for(int i=0;i<n;i++){
            if(color[i]==-1){
                if(bfsCol(M,i,0,color)==false){
                    return false;
                }
            }
        }
        return true;
    }
    boolean bfsCol(int M[][],int par,int col,int color[]){
        //color[par]=col;
        Queue<Integer> qu=new LinkedList<>();
        qu.add(par);
        while(!qu.isEmpty()){
            int curr=qu.poll();
            color[curr]=col;
            for(int i=0;i<n;i++){
                if(M[curr][i]==1&&color[i]==-1){
                    qu.offer(i);
                }
                else if(curr!=i&&M[curr][i]==1&&color[i]==col)
                    return false;
            }
            col=col-1;
        }
        return true;
    }

    boolean isCycle(){
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                if(dfsCycle(i,vis,-1)==true)
                    return true;
            }
        }
        return false;
    }

    boolean dfsCycle(int start,boolean vis[],int par){
        vis[start]=true;
        for(int i=0;i<n;i++){
            if(M[start][i]==1&&vis[i]==false){
                if(dfsCycle(i,vis,start)==true)
                    return true;
            }
            else if(M[start][i]==1&&vis[i]==true&&i!=par)
                return true;
        }
        return false;
    }
    

    void noStartdfs(){
        boolean vis[]=new boolean[n];

        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i,vis);
            }
        }
    }
    void withstartdfs(int start){
        boolean vis[]=new boolean[n];
        dfs(start,vis);
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i,vis);
            }
        }
    }
    void withoutstartdfsItr(){
        List<Integer> res=new ArrayList<>();
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs1(i,vis,res);
            }
        }
        System.out.println("DFS with default start node and iteration:");
        for(int x:res){
            System.out.print(x+" ");
        }
    }
    void withstartdfsitr(int st){
        boolean vis[]=new boolean[n];
        List<Integer> res=new ArrayList<>();
        dfs1(st,vis,res);
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs1(i,vis,res);
            }
        }
        for(int x:res){
            System.out.print(x+" ");
        }
    }
    void dfs(int start,boolean visited[]){
        
        System.out.print(start+" ");
        visited[start]=true;
        for(int i=0;i<n;i++){
            if(M[start][i]==1&&visited[i]==false){
                dfs(i,visited);
            }
        }
    }
    void dfs1(int start,boolean visited1[],List<Integer> ls){
        Stack<Integer> st=new Stack<>();
        st.push(start);
        //ls.add(start);
        while(!st.isEmpty()){
            int curr=st.pop();
            if(!visited1[curr]){
                ls.add(curr);
                visited1[curr]=true;
                for(int i=n-1;i>=0;i--){
                    if(M[curr][i]==1&&visited1[i]!=true){
                        st.push(i);
                    }
                }
            }
        }


    }
    void countConnects(){
        boolean vis[]=new boolean[n];
        
        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                dfs(i,vis);
                count++;
            }
        }
        System.out.println("Total number of components:"+count);
    }


}