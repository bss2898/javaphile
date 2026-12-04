
import java.util.*;
public class Matrix {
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
        //G.display();
        //System.out.println();
        //int st=sc.nextInt();
        boolean visited[]=new boolean[n];
        //System.out.print("Matrix Starting node without recursion:");
        //G.withoutstartdfsItr();
        G.countConnects();
    }

}
