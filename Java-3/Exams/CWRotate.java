import java.util.Scanner;
class Node{
	int data;
	Node next;
	public Node(int data){
		this.data=data;
		this.next=null;
	}
}
class CWRotate{
	public static void main(String args[]){
		Node head=null;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of nodes");
		int n=sc.nextInt();
		for(int i=0;i<n;i++){
			int data=sc.nextInt();
			head=insertLast(head,data);
		}
		System.out.println("Original linked list");
		printList(head);
		System.out.println("Enter k for rotation");
		int k=sc.nextInt();
		System.out.println("Rotated linked list");
		head=rotate(head,k);
		printList(head);
	}
	static Node rotate(Node head,int k){
		if(head==null)
			return null;
		int times=k%Lsize(head);
		for(int i=0;i<times;i++){
			head=oneRotate(head);
		}
		return head;
	}
	static Node oneRotate(Node head){
		Node temp=head;
		Node prev=head;
		while(temp.next!=null){	
			prev=temp;
			temp=temp.next;
		}
		prev.next=null;
		temp.next=head;
		head=temp;
		return head;
	}
	static int Lsize(Node head){
		Node temp=head;
		int c=0;
		while(temp!=null){
		c++;	
		temp=temp.next;
		}
		return c;
	}
	static void printList(Node head){
		Node temp=head;
		while(temp!=null){
		System.out.print(temp.data+" ");	
		temp=temp.next;
		}
	}
	static Node insertLast(Node head,int data){
		if(head==null){
			Node nod=new Node(data);
			return nod;
		}
		Node temp=head;
		while(temp.next!=null){
			temp=temp.next;
		}
		Node nod=new Node(data);
		temp.next=nod;
		return head;
	}
}