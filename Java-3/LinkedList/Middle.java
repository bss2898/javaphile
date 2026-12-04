import java.util.*;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
		this.next=null;
	}
}

class Middle{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Node head=null;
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
		//int ans=findMid(head);
		int ans=findMid2(head);
		System.out.println("Middle value:"+ans);
	}
	static int findMid(Node head){
		int c=0;
		Node temp=head;
		while(temp!=null){
			c++;
			temp=temp.next;
		}
		temp=head;
		for(int i=0;i<c/2;i++)
			temp=temp.next;
		return temp.data;
	}
	
	static int findMid2(Node head){
		Node tort=head;
		Node hare=head;
		while(hare!=null&&hare.next!=null){
			tort=tort.next;
			hare=hare.next.next;
		}
		return tort.data;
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
