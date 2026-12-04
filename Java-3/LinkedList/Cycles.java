import java.util.*;
class Node{
	int data;
	Node next;
	public Node(int x){
		this.data=x;
		this.next=null;
	}
} 
class Cycles{
	static Scanner sc=new Scanner(System.in);

	public static void main(String args[]){
		Node head=null;
		while(true){
			System.out.println("\n1.Insert\n2.To insert as a cycle");
            int ch=sc.nextInt();
			if(ch==1){
				head=insertBegin(head);
			}
			else if(ch==2)
				head=formCycle(head);
			else break;
			
		}
		//traverse(head);
		detectCycle(head);
	}
	static void detectCycle(Node head){
		int flag=0;
		HashSet<Node> hs=new HashSet<>();
		Node temp=head;
		hs.add(temp);
		temp=temp.next;
		while(temp.next!=null){
			if(hs.contains(temp)){
				flag=1;
				break;
			}
			hs.add(temp);
			temp=temp.next;

		}
		if(flag==1)
			System.out.println("Cycle detected");
		else 
			System.out.println("No cycle detected");
	}
	
	static Node insertBegin(Node head){
		System.out.println("Enter data:");
        int data=sc.nextInt();
        Node nod=new Node(data);
        nod.next=head;
        return nod;
    }
	
	static Node formCycle(Node head){
		if(head==null)
			return null;
		Node temp=head;
		while(temp.next!=null)
			temp=temp.next;
		temp.next=head;
		return head;
	}
	static void traverse(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println();
    }
	
}