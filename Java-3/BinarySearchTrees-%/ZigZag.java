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

class ZigZag{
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
		System.out.println("Nodes in zig-zag traversal are:\n");
		// See this for any 
		//magic(root);
		zag(root);
		//LevelOrder(root);
		//System.out.println("Count:"+count);
	}
	
	
	
	
	
	
	static void zag(Node root){
		if(root==null)
			return;
		boolean flag=false;
		
		Stack<Node> st1=new Stack<>();
		Stack<Node> st2=new Stack<>();
		st1.push(root);
		while(!st1.isEmpty()){
			int n=st1.size();
			for(int i=0;i<n;i++){
				Node p=st1.pop();
				System.out.print(p.data+" ");
				if(!flag){
				if(p.left!=null)
					st2.push(p.left);
				if(p.right!=null)
					st2.push(p.right);
				}
				else{
					if(p.right!=null)
						st2.push(p.right);
					if(p.left!=null)
						st2.push(p.left);
				}
			}
			Stack<Node> temp=st2;
			st2=st1;
			st1=temp;
			flag=!flag;
		}
	}
	static void magic(Node root){
		if(root==null)
			return;
		boolean flag=false;
		
		Stack<Node> st1=new Stack<>();
		Stack<Node> st2=new Stack<>();
		st1.push(root);
		while(!st1.isEmpty()){
			int n=st1.size();
			for(int i=0;i<n;i++){
				Node p=st1.pop();
				System.out.print(p.data+" ");
				if(flag){
				if(p.left!=null)
					st2.push(p.left);
				if(p.right!=null)
					st2.push(p.right);
				}
				else{
					if(p.right!=null)
						st2.push(p.right);
					if(p.left!=null)
						st2.push(p.left);
				}
			}
			st1=st2;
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

