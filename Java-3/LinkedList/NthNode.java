import java.util.*;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}

class NthNode{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Node head=null;
		int pos;
		while(true){
			System.out.println("If you want to insert node type yes otherwise no:");
			String res=sc.next();
			if(res.equals("yes")){
				head=insertNode(head);
				//printNodes(head);
			}
			else if(res.equals("no")){
				break;
			}
		}
		/*System.out.println("Enter position in linked list");
		pos=sc.nextInt();
		int ans=findNodeFromEnd(head,pos);
		if(ans==-1)
			System.out.println("Invalid position");
		else
		System.out.println(pos+" node value:"+ans);
		head=pairwiseSwap(head);
		*/
		printNodes(head);
		//segOddEvenPos(head);
		//printNodes(head);
		
		
		System.out.println("Enter key to search");
		int key=sc.nextInt();
		boolean res1=searchRec(head,key);
		if(res1)
			System.out.println("Element found through recursion!!");
		else
			System.out.println("Element not found");
		
	}
	
	static boolean searchRec(Node head,int key){
		if(head==null)
			return false;
		if(head.data==key)
			return true;
		return searchRec(head.next,key);
	}
	
	static boolean searchIter(Node head,int key){
		Node temp=head;
		while(temp!=null){
			if(temp.data==key)
				return true;
			temp=temp.next;
		}
		return false;
	}
	
	static Node segOddEvenPos(Node head){
		if(head==null||head.next==null)
			return head;
		ArrayList<Integer> odd=new ArrayList<>();
		ArrayList<Integer> even=new ArrayList<>();
		Node temp=head;
		int pos=1;
		while(temp!=null){
			if(pos%2!=0)
				odd.add(temp.data);
			else
				even.add(temp.data);
			temp=temp.next;
			pos++;
		}
		temp=head;
		int i=0;
		while(i<odd.size()){
			temp.data=odd.get(i++);
			temp=temp.next;
		}
		i=0;
		while(i<even.size()){
			temp.data=even.get(i++);
			temp=temp.next;
		}
		return head;
	}
	
	static Node segEvenOddPos(Node head){
		if(head==null||head.next==null)
			return head;
		ArrayList<Integer> even=new ArrayList<>();
		ArrayList<Integer> odd=new ArrayList<>();
		Node temp=head;
		int pos=1;
		while(temp!=null){
			if(pos%2==0)
				even.add(temp.data);
			else
				odd.add(temp.data);
			temp=temp.next;
			pos++;
		}
		temp=head;
		int i=0;
		while(i<even.size()){
			temp.data=even.get(i++);
			temp=temp.next;
		}
		i=0;
		while(i<odd.size()){
			temp.data=odd.get(i++);
			temp=temp.next;
		}
		return head;
	}
	
	static Node segOddEven(Node head){
		if(head==null)
			return head;
		ArrayList<Integer> odd=new ArrayList<>();
		ArrayList<Integer> even=new ArrayList<>();
		Node temp=head;
		while(temp!=null){
			if(temp.data%2!=0)
				odd.add(temp.data);
			else
				even.add(temp.data);
			temp=temp.next;
		}
		temp=head;
		int i=0;
		while(i<odd.size()){
			temp.data=odd.get(i++);
			temp=temp.next;
		}
		i=0;
		while(i<even.size()){
			temp.data=even.get(i++);
			temp=temp.next;
		}
		return head;
	}
	
	
	
	
	static Node segEvenOdd(Node head){
		if(head==null)
			return head;
		ArrayList<Integer> even=new ArrayList<>();
		ArrayList<Integer> odd=new ArrayList<>();
		Node temp=head;
		while(temp!=null){
			if(temp.data%2==0)
				even.add(temp.data);
			else
				odd.add(temp.data);
			temp=temp.next;
		}
		temp=head;
		int i=0;
		while(i<even.size()){
			temp.data=even.get(i++);
			temp=temp.next;
		}
		i=0;
		while(i<odd.size()){
			temp.data=odd.get(i++);
			temp=temp.next;
		}
		return head;
	}
	static void printNodes(Node head){
		while(head!=null){
			System.out.print(head.data+"->");
			head=head.next;
		}
		System.out.println();
	}
	
	static Node pairwiseSwap(Node head){
		if(head==null||head.next==null)
			return head;
		Node prev=null;
		Node cur=head;
		head=head.next;
		while(cur!=null&&cur.next!=null){
			Node next=cur.next;
			Node nextPair=next.next;
			next.next=cur;
			cur.next=nextPair;
			if(prev!=null)
				prev.next=next;
			prev=cur;
			cur=nextPair;
		}
		return head;
	}
	
	static int findNode(Node head,int pos){
		Node temp=head;
		int i=1;
		while(temp!=null&&i<pos){
			temp=temp.next;
			i++;
		}
		if(temp==null)
			return -1;
		return temp.data;
	}
	static int findNodeFromEnd(Node head,int pos){
		Node fast=head;
		Node slow=head;
		int i=0;
		while(i<pos){
			if(fast==null)
				return -1;
			fast=fast.next;
			i++;
		}
		while(fast!=null){
			fast=fast.next;
			slow=slow.next;
		}
		return slow.data;
	}
	static Node insertNode(Node head){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter data");
		int val=sc.nextInt();
		Node temp=new Node(val);
		if(head==null){
			return temp;
		}
		Node temp2=head;
		while(temp2.next!=null)
			temp2=temp2.next;
		temp2.next=temp;
		return head;
	}
}