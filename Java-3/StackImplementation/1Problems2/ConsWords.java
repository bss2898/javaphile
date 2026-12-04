import java.util.*;

class ConsWords{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String[]arr=new String[n];
		for(int i=0;i<n;i++)
			arr[i]=sc.next();
		
		System.out.println(countRemaining(arr));
	}
	
	static int countRemaining(String[]arr){
		Stack<String>st=new Stack<>();
		
		for(String s:arr){
			if(!st.isEmpty()&&st.peek().equals(s))
				st.pop();
			else st.push(s);
		}
		
		return st.size();
	}
}