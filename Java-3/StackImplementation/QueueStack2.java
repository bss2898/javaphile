import java.util.*;

class Stack2{
	Queue<Integer> q1=new LinkedList<>();
	Queue<Integer> q2=new LinkedList<>();
	
	void push(int x){
		q1.offer(x);
		
	}
	int pop(){
		if(q1.isEmpty())
		return -1;
		int t;
		//q2.offer(q1.poll());
		while(q1.size()!=1){
			q2.offer(q1.poll());
		}
		t=q1.poll();
		Queue<Integer> temp=q2;
		q2=q1;
		q1=temp;
		return t;
	}
	int top(){
		if(q1.isEmpty())
		return -1;
		int t3=-1;
		Queue<Integer> temp=new LinkedList<>(q1);
		
		while(!temp.isEmpty()){
			t3=temp.poll();
		}
		return t3;
	}
	void traverse(){
		if(q1.isEmpty()){
			System.out.println("Empty stack");
			return;
		}
		Queue<Integer> temp=new LinkedList<>(q1);
		ArrayList<Integer> al=new ArrayList<>();
		while(!temp.isEmpty()){
			al.add(0,temp.poll());
		}
		for(int x:al){
			System.out.print(x+" ");
		}
		
	}
	boolean Empty(){
		return q1.isEmpty();
	}
	
}

class QueueStack2{
	public static void main(String args[]){
		Stack2 st=new Stack2();
		Scanner sc=new Scanner(System.in);
		while(true){
			System.out.println("\n1.Push\n2.Pop\n3.Top\n4.Check Empty\n5.Traverse\n6.exit\nEnter:");
			int ch=sc.nextInt();
			switch(ch){
				case 1:System.out.println("Enter element:");
						int x=sc.nextInt();
						st.push(x);
						break;
				case 2:int elem=st.pop();
					if(elem==-1)
						System.out.println("Empty stack");
					else
						System.out.println("\n"+elem);
					break;
				case 3:int elem1=st.top();
					if(elem1==-1)
						System.out.println("Empty stack");
					else
						System.out.println("\n"+elem1);
					break;
				case 4:
				if(st.Empty())
					System.out.println("Stack is empty");
				else 
					System.out.println("Stack is not empty");
					break;
				case 5:st.traverse();
				break;
				default:return;
				//break;
				 
			}
		}
	}
}

