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

class Deletion{
	static Node root=null;
	static Scanner sc=new Scanner(System.in);
	public static void main(String args[]){
		System.out.println("Enter array size to insert:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter array:");
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		for(int i=0;i<n;i++)
			root=insertNode(root,arr[i]);
		System.out.println("The tree before deletion is:");
		Inorder(root);
		DeleteNode();
	}
	static void DeleteNode(){
		int val;
		while(true){
			System.out.println("\nEnter node to delete:");
			val=sc.nextInt();
			boolean done=deleteVal(val);
			if(done){
				System.out.println("Node deleted");
			}
			else{
				if(root==null)
					System.out.println("Tree is empty");
				else 
					System.out.println("Node not exists");
			}
			System.out.println("The tree after deletion is:");
			Inorder(root);
		}
	}
	
	static boolean deleteVal(int val){
		Node par=null,curr=root;
		if(curr==null)
			return false;
		while(curr!=null&&curr.data!=val){
			par=curr;
			if(val<curr.data)
				curr=curr.left;
			else 
				curr=curr.right;
		}
		if(curr==null)
			return false;
		if(curr.right==null&&curr.left==null){
			if(par==null){
				root=null;
			}
			else if(par.left==curr)
				par.left=null;
			else 
				par.right=null;
		}
		else if(curr.left==null){
			if(par==null)
				root=curr.right;
			else if(par.left==curr)
				par.left=curr.right;
			else 
				par.right=curr.right;
		}
		else if(curr.right==null){
			if(par==null)
				root=curr.left;
			else if(par.left==curr)
				par.left=curr.left;
			else 
				par.right=curr.left;
		}
		else{
			Node p=null,p1=curr.right;
			while(p1.left!=null){
				p=p1;
				p1=p1.left;
			}
			curr.data=p1.data;
			if(p==null)
				curr.right=p1.right;
			else
				p.left=p1.right;
		}
		return true;
	}
	
	static void Inorder(Node root){
		if(root!=null){
			Inorder(root.left);
			System.out.print(root.data+" ");
			Inorder(root.right);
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