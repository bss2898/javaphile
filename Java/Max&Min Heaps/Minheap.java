import java.util.*;

class Book{
	int bno;
	String Bn,auth;
	double price;
	public Book(int bno,String Bn,String auth,double price){
		this.bno=bno;
		this.Bn=Bn;
		this.auth=auth;
		this.price=price;
	}
}

class MinPrice implements Comparator<Book>{
	public int compare(Book b1,Book b2){
		if(b1.price==b2.price)
		return 0;
		else if(b1.price>b2.price)
		return 1;
		else 
			return -1;
	}
}

public class Minheap{
		public static void main(String []args){
				Scanner sc=new Scanner(System.in);
				System.out.println("Enter number of records:");
				int n=sc.nextInt();
				PriorityQueue<Book>pq=new PriorityQueue<>(new MinPrice());
				for(int i=1;i<=n;i++){
						System.out.println("Record "+i);
						int bn=sc.nextInt();
						String bname1=sc.next();
						String aut=sc.next();
						double p=sc.nextDouble();
						Book b1=new Book(bn,bname1,aut,p);
						pq.add(b1);
				}
				Iterator<Book> it=pq.iterator();
				while(it.hasNext()){
						Book b1=it.next();
						System.out.println("Book no:"+b1.bno+" Book name: "+b1.Bn+" Author:"+b1.auth+" Price:"+b1.price);
				}
		}
}
