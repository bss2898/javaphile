import java.util.*;

class RemConsSt{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String(Uppercase letters)");
		String s=sc.next();
		System.out.println(st(s));
	}
	
	public static String st(String s){
		Stack<Character> st=new Stack<>();
		for(int i=s.length()-1;i>=0;i--){
			char c=s.charAt(i);
			if(st.isEmpty()||st.peek()!=c)
				st.push(c);
		}
		StringBuilder sb=new StringBuilder();
		while(!st.isEmpty())
			sb.append(st.pop());
		return sb.toString();
	}
}
