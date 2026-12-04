import  java.util.*;
public class GraphLis{
    List<ArrayList<Integer>> lis;
    int n;
    public GraphLis(int n){
        lis=new ArrayList<>();
        for(int i=0;i<n;i++){
            lis.add(new ArrayList<>());
        }
    }
    void addEdge(int u,int v){
        lis.get(u).add(v);
        lis.get(v).add(u);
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
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number of vertices:");
        int n=sc.nextInt();
        
        GraphLis G=new GraphLis(n);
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
        System.out.print("Enter starting vertex:");
        int st=sc.nextInt();
        boolean visited[]=new boolean[n];
        G.dfs1(st,visited);
        System.out.println();
        System.out.print("Using iterative DFS:");
        boolean visited2[]=new boolean[n];
        G.dfs2(st,visited2);
    }

}

