import java.util.*;

class NextGreater1{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[]arr=new int[n];
		for(int i=0;i<n;i++)arr[i]=sc.nextInt();
		
		int[]res=nextGreater(arr);
		
		for(int x:res)System.out.print(x+" ");
	}
	
	static int[] nextGreater(int[]arr){
		int n=arr.length;
		int[]res=new int[n];
		Stack<Integer>st=new Stack<>();
		
		for(int i=n-1;i>=0;i--){
			while(!st.isEmpty()&&st.peek()<=arr[i])st.pop();
			
			res[i]=st.isEmpty()?-1:st.peek();
			
			st.push(arr[i]);
		}
		
		return res;
	}
}