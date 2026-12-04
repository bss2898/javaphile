// create an ArrayList of 'n' elements and print them using normal for loop.

import java.util.*;

class Create{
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
		System.out.println("ArrayList:");
		/*for(int i=0;i<c;i++){
			int x=st.get(i);
			System.out.print(x+" ");
		}*/
		/*for(Integer x:st){
				System.out.print(x+" ");
		}*/
		
		//Iterator it=st.iterator();
		/*while(it.hasNext()){
				System.out.print(it.next()+" ");
		}*/
		
		/*ListIterator<Integer> itr = st.listIterator();
		while(itr.hasNext()){
				System.out.print(itr.next()+" ");
		}*/
		/*Enumeration <Integer> er=Collections.enumeration(st);
		while(er.hasMoreElements()){
				System.out.print(er.nextElement()+" ");
		}*/
		st.forEach(x->System.out.print(x+" "));
		
	}
}