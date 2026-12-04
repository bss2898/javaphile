import java.util.*;

class delMiddle{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Stack<Integer> st=new Stack<>();
		delMiddle dM=new delMiddle();	
		while(true){
			System.out.println("1.Push\n2.Pop\n3.Traverse\n4.Delete Middle\nchoose:");
			int ch=sc.nextInt();
			switch(ch){
			case 1:System.out.println("Enter element:");
						int x=sc.nextInt();
						st.push(x);
						break;
				case 2:if(st.isEmpty())
							System.out.println("Empty stack");
					else
						System.out.println("\n"+st.pop());
					break;
				case 3:if(st.isEmpty())
							System.out.println("Empty stack");
						else
							
							dM.travel(st);
						break;
				case 4:if(st.isEmpty())
							System.out.println("Empty stack");
						else dM.delMid(st);
						break;
				default:return;
			}
		}
		
	}
	private void travel(Stack<Integer> st){
		for(int i=st.size()-1;i>=0;i--){
			System.out.print(st.get(i)+" ");
		}
		System.out.println();
	}
	void delMid(Stack<Integer> st){
		Stack<Integer> temp=new Stack<>();
	
		int mid=st.size()/2;
		for(int i=0;i<mid;i++)
		temp.push(st.pop());
		int x=st.pop();
		while(!temp.isEmpty()){
			st.push(temp.pop());
		}
		travel(st);
		System.out.println(x+" which is middle element is deleted");
	}
}