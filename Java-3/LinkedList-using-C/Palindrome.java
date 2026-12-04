import java.util.*;
class Node{
	int data;
	Node next;
	public Node(int data){
		this.data=data;
		root=NULL;
	}
}
class Palindrome{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Node head=NULL;
		while(true){
		System.out.println("If you want to insert node press 1 other anyother number");
		int ch=sc.nextInt();
		if(ch==1){
			System.out.println("Enter node value:");
			int num=sc.nextInt();
			head=Ibegin(head,num);
		}
		else 
			break;
		}
		printList(head);
	}
	static void Ibegin(Node head,int data){
		Node n=new Node(data);
		if(head==NULL){
			head=n;
			n.next=NULL;
		}
		else{
			n.next=head;
			head=n;
		}
		return head;
	}
	static void printList(Node head){
		Node temp=head;
		while(temp!=NULL){
			System.out.println(temp.data+"->");
		}
		
	}
}
