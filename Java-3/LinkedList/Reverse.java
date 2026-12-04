import java.util.*;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}

class Reverse{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Node head=null;
		while(true){
			System.out.println("If you want to insert node type yes otherwise no:");
			String res=sc.next();
			if(res.equals("yes")){
				head=insertNode(head);
				printNodes(head);
			}
			else if(res.equals("no")){
				break;
			}
		}
		//System.out.println("Reverse using iteration:");
		//revNodes1(head);
		//System.out.println("Reverse using recursion:");
		//revNodes2(head);
		System.out.println("Reverse using stack:");
		revNodes3(head);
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

	static void printNodes(Node head){
		while(head!=null){
			System.out.print(head.data+"->");
			head=head.next;
		}
		System.out.println();
	}

	static void revNodes1(Node head){
		Node cur=head,prev=null,next1;
		while(cur!=null){
			next1=cur.next;
			cur.next=prev;
			prev=cur;
			cur=next1;
		}
		printNodes(prev);
	}

	static void revNodes2(Node head){
		Node newHead=revRec(head);
		printNodes(newHead);
	}

	static Node revRec(Node head){
		if(head==null||head.next==null)
			return head;
		Node newHead=revRec(head.next);
		head.next.next=head;
		head.next=null;
		return newHead;
	}

	static void revNodes3(Node head){
		Stack<Node> st=new Stack<>();
		while(head!=null){
			st.push(head);
			head=head.next;
		}
		Node newHead=st.pop();
		Node temp=newHead;
		while(!st.isEmpty()){
			temp.next=st.pop();
			temp=temp.next;
		}
		temp.next=null;
		printNodes(newHead);
	}
}