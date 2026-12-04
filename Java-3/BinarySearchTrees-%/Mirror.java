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

class Mirror{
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
			System.out.println("Mirroring using recursion");
			System.out.println("Tree before reverse:\n");
			LevelOrderSt(root);
			root=doMirror(root);
			System.out.println("Tree after reverse:\n");
			LevelOrderSt(root);
		
		}
		
		static Node doMirror(Node root){
			if(root==null)
				return null;
			Node right=root.right;
			Node left=root.left;
			root.right=doMirror(left);
			root.left=doMirror(right);
			return root;
		}
		
		static void LevelOrderSt(Node root){
		if(root==null)
			return;
		//Stack<Integer> st=new Stack<>();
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
			System.out.println();
		}
		
	}
		static Node DomiReversi(Node root){

		if(root==null)
			return null;

		Queue<Node> q=new LinkedList<>();

		q.offer(root);

		while(!q.isEmpty()){

			int n=q.size();
			ArrayList<Node> al=new ArrayList<>();
			for(int i=0;i<n;i++){
				Node temp=q.poll();
				al.add(temp);
				
				if(temp.left!=null)
					q.offer(temp.left);
				if(temp.right!=null)
					q.offer(temp.right);
			}

			int i=0,j=al.size()-1;

			while(i<j){
				int exc=al.get(i).data;
				al.get(i).data=al.get(j).data;
				al.get(j).data=exc;
				i++;
				j--;
			}
		}

		return root;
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

