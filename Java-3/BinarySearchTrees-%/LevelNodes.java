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

class LevelNodes{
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
		//System.out.println("Height of the tree:"+FHeightRec(root));
		System.out.println("Enter level number");
		int l=sc.nextInt();
		
		//FNodesLevel(root,l);
		//Width(root);
		FNodesLevel(root,l);
			
	}
	
		static void Width(Node root){
		if(root==null)
			return;
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		int h=1;
		int max=0;
		while(!q.isEmpty()){
			int n=q.size();
			if(n>max)
				max=n;
			for(int i=0;i<n;i++){
				Node p=q.poll();
				if(p.left!=null)
					q.offer(p.left);
				if(p.right!=null)
					q.offer(p.right);
			}
			h++;
		}
		System.out.println("Width of BST is:"+max);
	}
	
	
	static void FNodesLevel(Node root,int l){
		if(root==null)
			return;
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		int h=1;
		int max=0;
		boolean flag=false;
		while(!q.isEmpty()){
			int n=q.size();
			if(h==l){
				flag=true;
			}
			for(int i=0;i<n;i++){
				Node p=q.poll();
				if(flag)
					System.out.print(p.data+" ");
				if(p.right!=null)
					q.offer(p.right);
				if(p.left!=null)
					q.offer(p.left);
				
			}
			if(flag)return;
			h++;
		}
		System.out.println("Level does not exist");
	}
	static void FNodes(Node root){
		if(root==null)
			return;
		Queue<Node> q=new LinkedList<>();
		q.offer(root);
		int h=1;
		while(!q.isEmpty()){
			int n=q.size();
			System.out.println("Level "+h+":"+n);
			for(int i=0;i<n;i++){
				Node p=q.poll();
				if(p.left!=null)
					q.offer(p.left);
				if(p.right!=null)
					q.offer(p.right);
			}
			h++;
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


