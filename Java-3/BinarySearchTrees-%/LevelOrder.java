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

class LevelOrder{
		static int count=0;
		public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Node root=null;
		while(true){
			System.out.println("Enter 1 to insert");
			int ch=sc.nextInt();
			if(ch==1){
				System.out.println("Enter node data");
				int data=sc.nextInt();
				root=insertNode(root,data);
			}
			else 
				break;
		}
		System.out.println("Nodes using Reverse Level-Order(n to 1) traversal are:\n");
		LevelOrderSt(root);
		//LevelOrder(root);
		//System.out.println("Count:"+count);
	}
	
	static void LevelOrderSt(Node root){
		if(root==null)
			return;
		Stack<Integer> st=new Stack<>();
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		while(!q.isEmpty()){
			int n=q.size();
			for(int i=0;i<n;i++){
				Node p=q.poll();
				st.push(p.data);
				if(p.left!=null)
					q.offer(p.left);
				if(p.right!=null)
					q.offer(p.right);
				
				
			}
		}
		while(!st.isEmpty()){
			System.out.print(st.pop()+" ");
		}
	}
	
	static void LevelOrderRev(Node root){
		if(root==null)
			return;
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		while(!q.isEmpty()){
			int n=q.size();
			for(int i=0;i<n;i++){
				Node p=q.poll();
				System.out.print(p.data+" ");
				if(p.right!=null)
					q.offer(p.right);
				if(p.left!=null)
					q.offer(p.left);
				
			}
		}
	}
	
	
	
	static void LevelOrder(Node root){
		if(root==null)
			return;
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		while(!q.isEmpty()){
			int n=q.size();
			for(int i=0;i<n;i++){
				Node p=q.poll();
				System.out.print(p.data+" ");
				if(p.left!=null)
					q.offer(p.left);
				if(p.right!=null)
					q.offer(p.right);
			}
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

