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

class NextRight{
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
		System.out.println("ENter node to search");
		int x=sc.nextInt();
		Node found=findX(root,x);
		if(found==null)
			System.out.println("No such root exists");
		else
			System.out.println("Right node is:"+found.data);	
	}
	static Node findX(Node root,int x){
		if(root==null)
			return null;
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		while(!q.isEmpty()){	
			int n=q.size();
			
			for(int i=0;i<n;i++){
				Node p=q.poll();
				if(x==p.data)
				{
					if(i==n-1)
						return null;
					Node temp=q.poll();
						
					return temp; 
				}
				if(p.left!=null)
					q.offer(p.left);
				if(p.right!=null)
					q.offer(p.right);
				
			}
			
		}
		return null;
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