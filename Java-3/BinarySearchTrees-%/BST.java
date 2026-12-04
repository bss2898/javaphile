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

class BST{
	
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
		System.out.println("\nInorder Traversal");
		Inorder(root);
		System.out.println("\nPostOrder Traversal");
		postorder(root);
		System.out.println("\nPreorder Traversal");
		Preorder(root);
	}
	static void Inorder(Node root){
		if(root!=null){
			Inorder(root.left);
			System.out.print(root.data+" ");
			Inorder(root.right);
		}
	}
	
	static void postorder(Node root){
		if(root!=null){
			postorder(root.left);
			postorder(root.right);
			System.out.print(root.data+" ");
		}
	}
	
	static void Preorder(Node root){
		if(root!=null){
			System.out.print(root.data+" ");
			Preorder(root.left);
			Preorder(root.right);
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

