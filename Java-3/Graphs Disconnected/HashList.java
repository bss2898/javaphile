import java.util.Scanner;

public class HashList {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of nodes:");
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
        System.out.println("Graph:");
        G.display();
        System.out.println("Enter starting vertex:");
        int st=sc.nextInt();
        boolean[] visited=new boolean[n];
        System.out.println("Iterative dfs for disconnected graph(with start vertex):");
        G.dfs4itrst(st);
        
    }
}
