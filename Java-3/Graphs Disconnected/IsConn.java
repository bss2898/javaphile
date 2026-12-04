import java.util.*;
class IsConn{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of nodes:");
        int n=sc.nextInt();
        Graph G1=new Graph(n);
        while(true){
            System.out.println("enter -1 to exit or any other to insert edge");
            int choice=sc.nextInt();
            if(choice==-1)
                break;
            int u=sc.nextInt();
            int v=sc.nextInt();
            G1.addEdge(u,v,n);
        }
       // System.out.println("Graph:");
        //G1.display();
        boolean[] visited=new boolean[n];
        int pass=0;
        G1.countConnects();

    }
}