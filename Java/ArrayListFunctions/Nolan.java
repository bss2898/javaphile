// create an ArrayList of 'n' elements and print them using normal for loop.

import java.util.*;

class Nolan{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer> st=new ArrayList<>();
		System.out.println("Enter number of elements:");
		int c=sc.nextInt();
		System.out.println("Enter "+c+" numbers");
		for(int i=0;i<c;i++){
			int x=sc.nextInt();
			st.add(x);
		}
		System.out.println("ArrayList before removal:");
		
		for(Integer x:st){
				System.out.print(x+" ");
		}
		System.out.printf("\nArrayList after removal:\n");
		
		for(Integer x:st){
				if(x%2==0)
					continue;
				System.out.print(x+" ");
		}
	}
}