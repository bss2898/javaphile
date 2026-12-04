import java.util.*;

class SortStack{
	public static void main(String args[])throws Exception{
		Scanner sc=new Scanner(System.in);
		
		Stack<Integer> st=new Stack<>();
		System.out.println("Enter numbers then any letter to stop");
		while(true){
			try{
				int num=sc.nextInt();
				st.push(num);
			}catch(Exception e){
				break;
			}
		}
		
		Sort(st);
	}
	static void Sort(Stack<Integer> st){
		System.out.println("Stack before sorting");
		printStack(st);
		
		Stack<Integer> temp=new Stack<>();
		
		while(!st.isEmpty()){
			int num=st.pop();
			
			while(!temp.isEmpty()&&temp.peek()>num){
				st.push(temp.pop());
			}
			
			temp.push(num);
		}
		
		while(!temp.isEmpty()){
			st.push(temp.pop());
		}
		
		System.out.println("\nStack after sorting");
		printStack(st);
	}
	static void printStack(Stack<Integer> st){
		Stack<Integer> temp=new Stack<>();
		
		while(!st.isEmpty()){
			int x=st.pop();
			System.out.print(x+" ");
			temp.push(x);
		}
		
		while(!temp.isEmpty()){
			st.push(temp.pop());
		}
	}
}