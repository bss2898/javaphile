// create an ArrayList of 'n' elements and print them using normal for loop.

import java.util.*;

class Berg{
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
		System.out.println("Enter a number to check:");
		int p=sc.nextInt();
		int count=0;
		for(Integer x:st){
				if(x==p)
					count++;
		}
		System.out.print(p+" repeated "+count);
	}
}