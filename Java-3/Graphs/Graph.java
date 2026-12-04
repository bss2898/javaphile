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

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number of vertices:");
        int n=sc.nextInt();
        
        Graph G=new Graph(n);
        while(true){
            System.out.println("enter -1 to exit or any other to insert edge");
            int choice=sc.nextInt();
            if(choice==-1)
                break;
            int u=sc.nextInt();
            int v=sc.nextInt();
            G.addEdge(u,v,n);
        }
        G.display();
        System.out.println("Enter starting vertex:");
        int st=sc.nextInt();
        boolean visited[]=new boolean[n];
        G.dfs(st,visited);
        boolean visited1[]=new boolean[n];
        List<Integer> ls=new ArrayList<>();
        G.dfs1(st,visited1,ls);
        System.out.println();
        System.out.println("Iterative dfs:");
        for ( int x : ls){
            System.out.print(x+" ");
        }
    }
}
