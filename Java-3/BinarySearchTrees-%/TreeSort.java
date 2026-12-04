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

class TreeSort{
	static int n;
	static int c=0;
	static int arr[];
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Node root=null;
		System.out.println("Enter size of array");
		n=sc.nextInt();
		System.out.println("Enter array:");
		arr=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
			root=insertNode(root,arr[i]);
		}
		Inorder(root);
		System.out.println("After sorting:");
		for(int i=0;i<n;i++)
			System.out.print(arr[i]+" ");
	}
	static void Inorder(Node root){
		if(root!=null){
			Inorder(root.left);
			arr[c++]=root.data;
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

