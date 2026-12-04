import java.util.*;

class LL{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		LinkedList<Integer> lis=new LinkedList<>();

		System.out.println("Enter number of elements");
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
				int a=sc.nextInt();
				lis.add(a);
		}
		System.out.println("List contains");
		//1st technique
		/*for(int j=0;j<n;j++)
			System.out.print(lis.get(j)+" ");
		//2nd technique
		for(Integer c:lis)
			System.out.print(c+" ");
		//3rd technique
		Iterator it=lis.iterator();
		while(it.hasNext()){
				System.out.print(it.next()+" ");
		}
		//4th technique
		ListIterator it=lis.listIterator();
		while(it.hasNext()){
				System.out.print(it.next()+" ");
		}*/
		lis.forEach((x)->System.out.print(x+" "));
		/*System.out.println("First and last elements:"+lis.getFirst()+" "+lis.getLast());
		lis.removeFirst();
		lis.removeLast();
		System.out.println("Enter an elemenAfter deleting first and last elements");
		lis.forEach((x)->System.out.print(x+" "));*/
		
		System.out.println("Enter an element to search");
		int ch=sc.nextInt();
		boolean k=lis.contains(ch);
		if(k==true)
			System.out.println(ch+" exists in the list");
		else
			System.out.println(ch+ " does not exists in the list");
	}
}

