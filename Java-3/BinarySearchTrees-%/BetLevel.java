import java.util.*;

class Node{
	int data;
	Node left,right;
	public Node(int x){
		data=x;
		left=null;
		right=null;
	}
	
}

class BetLevel{
	static int count=0;
		public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Node root=null;
			System.out.println("Enter array size to insert:");
			int n=sc.nextInt();
			int arr[]=new int[n];
			System.out.println("Enter array:");
			for(int i=0;i<n;i++)
				arr[i]=sc.nextInt();
			for(int i=0;i<n;i++)
				root=insertNode(root,arr[i]);
		System.out.println("Enter two levels");
		int l1=sc.nextInt();
			int l2=sc.nextInt();
		System.out.println("Levels between nodes are:\n");
		between(root,Math.min(l1,l2),Math.max(l1,l2));
		
		
			
	}
	
	
	static void between(Node root,int l1,int l2){
		if(root==null)
			return;
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		int curr=1;
		while(!q.isEmpty()){	
			int n=q.size();
		
			for(int i=0;i<n;i++){
				Node p=q.poll();
				if(l1<=curr&&l2>=curr)
					System.out.print(p.data+" ");
				if(p.left!=null)
					q.offer(p.left);
				if(p.right!=null)
					q.offer(p.right);
				
			}
			System.out.println();
			curr++;
		}
	}
	static Node insertNode(Node root,int x){
		Node temp=new Node(x);
		if(root==null){
			root=temp;
			return root;
		}
		Node par=null;
		Node curr=root;
		while(curr!=null){
			par=curr;
			if(curr.data>x){
				curr=curr.left;
			}
			else if(curr.data<x){
				curr=curr.right;
			}
			else{
				System.out.println("NO duplicates allowed");
				return root;
			}
		}
		if(x<par.data){
			par.left=temp;
		}
		else if(x>par.data)
			par.right=temp;
		else
			System.out.println("No dups allowed");
		return root;
		}

}
