import java.util.*;

class Graph{
	int n;
	int[][] Mat;
	public Graph(int n){
		this.n=n;
		Mat=new int[n][n];
		for(int i=0;i<n;i++){
			Mat[i][i]=1;
		}
	}
	void addEdge(int u,int v){
		Mat[u][v]=1;
		Mat[v][u]=1;
	}
	void printG(){
		for(int i=0;i<n;i++){
			System.out.println();
			for(int j=0;j<n;j++){
				System.out.print(Mat[i][j]+" ");
			}
		}
		
	}
	

}
class First{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of vertices:");
		int n=sc.nextInt();
		Graph graph=new Graph(n);
		while(true){
			System.out.println("\nEnter 1 to create edge 2 to print and -1 to exit");
			int ch=sc.nextInt();
			if(ch==1){
				System.out.println("Enter vertice to establish connection");
				int u=sc.nextInt();
				int v=sc.nextInt();
				if(u<n&&v<n&&u>=0&&v>=0){
					graph.addEdge(u,v);
				}
				else{
					System.out.println("Vertices does not exist");
				}
			}
			else if(ch==2)
				graph.printG();
			else 
				break;
		}
		graph.printG();
	}
}

