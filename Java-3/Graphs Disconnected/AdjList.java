
import java.util.Scanner;

public class AdjList {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of nodes:");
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
        System.out.println("Graph:");
        G.display();
        boolean[] visited=new boolean[n];
        //System.out.println("recursive dfs for disconnected graph(without start vertex):");
        //G.dfs1rec();
        //System.out.println("Enter start vertex:");
        //int st=sc.nextInt();
        //System.out.println("Iterative dfs for disconnected graph(with start vertex):");
        //G.dfs2recst(st,visited);
        //G.dfs4itst(st);\
        G.countConnects();
    }
}
