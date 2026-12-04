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
    void dfs1(int start,boolean visited[]){
        visited[start]=true;
        System.out.print(start+" ");
        for(int x:GMap.get(start)){
            if(!visited[x]){
                dfs1(x,visited);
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
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number of vertices:");
        int n=sc.nextInt();
        
        GraphHash G=new GraphHash(n);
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
        System.out.println("Enter starting vertex:");
        int st=sc.nextInt();
        boolean visited[]=new boolean[n];
        System.out.print("Using recursive DFS:");
        G.dfs1(st,visited);
        System.out.println();
        System.out.print("Using iterative DFS:");
        boolean visited2[]=new boolean[n];
        G.dfs2(st,visited2);
    }

}