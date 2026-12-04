import java.util.*;

class ReverseQueue{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		Queue<Integer> q=new LinkedList<>();
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
			q.offer(arr[i]);
		}
		for(int i=0;i<n;i++){
			System.out.print(" "+arr[i]);
		}
		q=revQ1(q);
		System.out.println();
		for(int i=0;i<n;i++){
			System.out.print(" "+q.poll());
		}
	}
	static Queue<Integer> revQ1(Queue<Integer> q){
		Stack<Integer> st=new Stack<>();
		while(!q.isEmpty())
			st.push(q.poll());
		while(!st.isEmpty())
			q.offer(st.pop());
		return q;
		
	}
	static Queue<Integer> revQ(Queue<Integer> q){
		if(q.isEmpty())
			return q;
		if(q.size()==1)
			return q;
		int temp=q.poll();
		revQ(q);
		q.offer(temp);
		return q;
	}

}