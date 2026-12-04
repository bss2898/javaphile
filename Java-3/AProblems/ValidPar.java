import java.util.*;

class ValidPar{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		Stack<Character> st = new Stack<>();

		for(char x : str.toCharArray()){

			if(x=='(' || x=='{' || x=='['){
				st.push(x);
			}
			else if(x==')'){
				if(st.isEmpty() || st.pop()!='('){
					System.out.println("Invalid");
					return;
				}
			}
			else if(x=='}'){
				if(st.isEmpty() || st.pop()!='{'){
					System.out.println("Invalid");
					return;
				}
			}
			else if(x==']'){
				if(st.isEmpty() || st.pop()!='['){
					System.out.println("Invalid");
					return;
				}
			}
		}

			if(st.isEmpty())
				System.out.println("Valid");
			else
				System.out.println("Invalid");
	}
}