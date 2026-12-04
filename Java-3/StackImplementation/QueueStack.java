import java.util.*;

class Stack1{
	public Stack1(){};
	Queue<Integer> q1=new LinkedList<>();
	Queue<Integer> q2=new LinkedList<>();
	
	void push(int x){
		if(q1.isEmpty()){
			q1.offer(x);
			return;
		}
		else{
			q2.offer(x);
			while(!q1.isEmpty()){
				q2.offer(q1.poll());
			}
			Queue<Integer> temp=q2;
			q2=q1;
			q1=temp;
		}
		
	}
	int pop(){
		if(!q1.isEmpty())
		return q1.poll();
		else return -1;
	}
	int top(){
		if(!q1.isEmpty())
		return q1.peek();
		else return -1;
	}
	boolean Empty(){
		return q1.isEmpty();
	}
	void trav(){
		q2=q1;
		while(!q2.isEmpty()){
			System.out.print(q2.remove()+" ");
		}
	}
	
}

class QueueStack{
	public static void main(String args[]){
		Stack1 st=new Stack1();
		Scanner sc=new Scanner(System.in);
		while(true){
			System.out.println("\n1.Push\n2.Pop\n3.Top\n4.Check Empty\n5.Traverse\n6.Exit\nEnter:");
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
				if(!st.Empty())
					System.out.println("Stack is not empty");
				else 
					System.out.println("Stack is empty");
					break;
				case 5:st.trav();
				break;
				default:return;
				//break;
				 
			}
		}
	}
}

