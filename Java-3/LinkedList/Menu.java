import java.util.*;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

class Menu{
    static Scanner sc=new Scanner(System.in);

    public static void main(String args[]){
        Node head=null;
        while(true){
            System.out.println("\n1.Insert\n2.Delete\n3.Traverse\n4.Length Iteration\n5.Length Recursion\n6.Shift Last to First Iteration\n7.Shift Last to First Recursion\n8.Exit");
            int ch=sc.nextInt();
            switch(ch){
                case 1:head=insertNode(head);break;
                case 2:head=deleteNode(head);break;
                case 3:traverse(head);break;
                case 4:System.out.println(lengthIter(head));break;
                case 5:System.out.println(lengthRec(head));break;
                case 6:head=shiftIter(head);break;
                case 7:head=shiftRec(head);break;
                case 8:System.exit(0);
            }
        }
    }

    static Node insertNode(Node head){
        System.out.println("Enter data:");
        int data=sc.nextInt();
        System.out.println("1.Begin\n2.End\n3.Position");
        int ch=sc.nextInt();
        if(ch==1)return insertBegin(head,data);
        if(ch==2)return insertEnd(head,data);
        if(ch==3)return insertPos(head,data);
        return head;
    }

    static Node insertBegin(Node head,int data){
        Node nod=new Node(data);
        nod.next=head;
        return nod;
    }

    static Node insertEnd(Node head,int data){
        Node nod=new Node(data);
        if(head==null)return nod;
        Node temp=head;
        while(temp.next!=null)
            temp=temp.next;
        temp.next=nod;
        return head;
    }

    static Node insertPos(Node head,int data){
        System.out.println("Enter position:");
        int pos=sc.nextInt();
        if(pos==1)return insertBegin(head,data);
        Node temp=head;
        for(int i=1;i<pos-1&&temp!=null;i++)
            temp=temp.next;
        if(temp==null)return head;
        Node nod=new Node(data);
        nod.next=temp.next;
        temp.next=nod;
        return head;
    }

    static Node deleteNode(Node head){
        if(head==null)return head;
        System.out.println("1.Begin\n2.End\n3.Position");
        int ch=sc.nextInt();
        if(ch==1)return deleteBegin(head);
        if(ch==2)return deleteEnd(head);
        if(ch==3)return deletePos(head);
        return head;
    }

    static Node deleteBegin(Node head){
        return head.next;
    }

    static Node deleteEnd(Node head){
        if(head.next==null)return null;
        Node temp=head;
        while(temp.next.next!=null)
            temp=temp.next;
        temp.next=null;
        return head;
    }

    static Node deletePos(Node head){
        System.out.println("Enter position:");
        int pos=sc.nextInt();
        if(pos==1)return deleteBegin(head);
        Node temp=head;
        for(int i=1;i<pos-1&&temp.next!=null;i++)
            temp=temp.next;
        if(temp.next==null)return head;
        temp.next=temp.next.next;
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

    static int lengthIter(Node head){
        int c=0;
        while(head!=null){
            c++;
            head=head.next;
        }
        return c;
    }

    static int lengthRec(Node head){
        if(head==null)return 0;
        return 1+lengthRec(head.next);
    }

    static Node shiftIter(Node head){
        if(head==null||head.next==null)return head;
        Node prev=null,temp=head;
        while(temp.next!=null){
            prev=temp;
            temp=temp.next;
        }
        prev.next=null;
        temp.next=head;
        return temp;
    }

    static Node shiftRec(Node head){
        if(head==null||head.next==null)return head;
        Node newHead=shiftRec(head.next);
        head.next.next=head;
        head.next=null;
        return newHead;
    }
}