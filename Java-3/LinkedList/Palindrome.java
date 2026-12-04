import java.util.*;
class Node{
	int data;
	Node next;
	public Node(int data){
		this.data=data;
		this.next=null;
	}
}
class Palindrome{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Node head=null;
		while(true){
		System.out.println("If you want to insert node press 1 or 2 for default list other anyother number");
		int ch=sc.nextInt();
		if(ch==1){
			System.out.println("Enter node value:");
			int num=sc.nextInt();
			head=Ibegin(head,num);
		}
		else if(ch==2){
			createDefault(head);
		}
		else 
			break;
		}
		printList(head);
		boolean isPal=check(head);
		if(isPal)
			System.out.println("Is a palindrome");
		else
			System.out.println("Is not a palindrome");
	}
	static void createDefault(Node head){
		for(int i=0;i<10;i++){
			Node n=new Node(i);
		if(head==null){
			head=n;
			head.next=null;
		}
		else{
			n.next=head;
			head=n;
		}
		}
		
		return head;
	}
	static Node Ibegin(Node head,int data){
		Node n=new Node(data);
		if(head==null){
			head=n;
			head.next=null;
		}
		else{
			n.next=head;
			head=n;
		}
		return head;
	}
	static void printList(Node head){
		Node temp=head;
		while(temp!=null){
			System.out.print(temp.data+"->");
			temp=temp.next;
		}
		System.out.print("null");
	}
	static boolean check(Node head){
		Stack<Integer> st=new Stack<>();
		Node temp=head;
		int c=0;
		while(temp.next!=null){
			st.push(temp.data);
			temp=temp.next;
			c++;
		}
		temp=head;
		for(int i=1;i<=c/2;i++){
			if(temp.data!=st.pop())
				return false;
		}
		return true;
		
	}	
}
