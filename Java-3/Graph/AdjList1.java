import java.util.*;

class List{
	int n;
	//ArrayList<ArrayList<Integer>> rep=new ArrayList<>();
	ArrayList<ArrayList<int []>> rep; 
	ArrayList<int []> inner;
	int arr[];
	public List(int n){
		this.n=n;
		rep=new ArrayList<>();
		inner=new ArrayList<>();
		for(int i=0;i<n;i++)
			rep.add(inner);
		arr=new int[2];
		
	}
	void addEdge(int u,int v,int w){
		this.arr[0]=v;
		this.arr[1]=w;
		inner.add(arr);
		rep.add(u,inner);
	}
	void printG(){
		for(int i=0;i<n;i++) {
			for(int[] a: rep.get(i)){
				System.out.println(a[0]+" "+a[1]);
			}
		}
			
		
	}
	

}
class AdjList1{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of vertices:");
		int n=sc.nextInt();
		List graph=new List(n);
		while(true){
			System.out.println("\nEnter 1 to create edge 2 to print and -1 to exit");
			int ch=sc.nextInt();
			if(ch==1){
				System.out.println("Enter vertice to establish connection");
				int u=sc.nextInt();
				int v=sc.nextInt();
				int w=sc.nextInt();
				if(u<n&&v<n&&u>=0&&v>=0){
					graph.addEdge(u,v,w);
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

