import java.util.*;

class OOfOne{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		MyStack st=new MyStack();
		while(true){
			System.out.println("\n1.Push\n2.Pop\n3.Top\n4.GetMin\n5.Check Empty\n6.Exit\nEnter:");
			int ch=sc.nextInt();
			switch(ch){
				case 1:
					int x=sc.nextInt();
					st.push(x);
					break;
				case 2:
					if(st.isEmpty())System.out.println("Empty stack");
					else System.out.println(st.pop());
					break;
				case 3:
					if(st.isEmpty())System.out.println("Empty stack");
					else System.out.println(st.top());
					break;
				case 4:
					if(st.isEmpty())System.out.println("Empty stack");
					else System.out.println(st.getMin());
					break;
				case 5:
					System.out.println(st.isEmpty()?"Empty":"Not Empty");
					break;
				default:
					return;
			}
		}
	}
}

class MyStack{
	
	Stack<Integer> st=new Stack<>();
	Stack<Integer> small=new Stack<>();
	
	void push(int x){
		st.push(x);
		if(small.isEmpty()||x<=small.peek())small.push(x);
	}
	
	int pop(){
		int ret=st.pop();
		if(ret==small.peek())small.pop();
		return ret;
	}
	
	int top(){
		return st.peek();
	}
	
	int getMin(){
		return small.peek();
	}
	
	boolean isEmpty(){
		return st.isEmpty();
	}
}