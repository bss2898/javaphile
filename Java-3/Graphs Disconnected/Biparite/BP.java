import java.util.*;

public class BP{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //GraphLis G=new GraphsLis(n);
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
        boolean ans=G.isBp();
        G.display();
        if(ans)
            System.out.println("Biparite");
        else
            System.out.println("Not biparite");
        boolean ans1=G.isCycle();
        if(ans1)
            System.out.println("Cycle is present");
        else
            System.out.println("No cycls is present");
    }
}
