import java.util.*;

class RevStack{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Stack<Integer> st=new Stack<>();
		RevStack dM=new RevStack();	
		while(true){
			System.out.println("1.Push\n2.Pop\n3.Traverse\n4.Reverse stack\nchoose:");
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
						else {
							System.out.println("Before reversal:\n");
							dM.travel(st);
							reverse(st);
							System.out.println("After reversal:\n");
							dM.travel(st);
						}
						break;
				default:return;
			}
		}
		
	}
	void travel(Stack<Integer> st){
		System.out.println("Stack:\n");
		for(int i=st.size()-1;i>=0;i--){
			if(i!=st.size()-1)
			System.out.println(" _");
			System.out.println("["+st.get(i)+"]");
			System.out.println(" -");
		}
		//System.out.println();
	}

	static void reverse(Stack<Integer> st){
        if(st.isEmpty())
            return;
        int x = st.pop();    
        reverse(st);       
        insertBottom(st, x);   
    }

    static void insertBottom(Stack<Integer> st, int x){
        if(st.isEmpty()){
            st.push(x);
            return;
        }

        int temp = st.pop();
        insertBottom(st, x);
        st.push(temp);
    }
		
	}
	
