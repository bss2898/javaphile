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

class Leaves{
	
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
		System.out.println("Leaf nodes using Level-Order traversal are:\n");
		LevelOrder(root);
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
	
	static void LeafInorder(Node root){
		if(root!=null){
			LeafInorder(root.left);
			if(root.left==null&&root.right==null)
				System.out.print(root.data+" ");
			LeafInorder(root.right);
		}
			
	}
	static void LPorder(Node root){
		if(root!=null){
			if(root.left==null&&root.right==null)
				System.out.print(root.data+" ");
			LPorder(root.left);
			
			LPorder(root.right);
		}
	}
	static void LPostorder(Node root){
		if(root!=null){
			LPostorder(root.left);
			LPostorder(root.right);
			if(root.left==null&&root.right==null)
				System.out.print(root.data+" ");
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

