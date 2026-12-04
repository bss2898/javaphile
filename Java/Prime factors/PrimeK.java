//Kth smallest and Kth 
import java.util.*;
class iron{
	public static int give(int n,int k){
		ArrayList<Integer> st=new ArrayList<>();
			while(n%2==0){
				if(st.contains(2)==false)
				st.add(2);
				n=n/2;
			}
			for(int i=3;i*i<=n;i=i+2){
					while(n%i==0){
							if(st.contains(i)==false)
							st.add(i);
							n=n/i;
					}
			}
			if(n>1)
				st.add(n);
			int r;
			if(k>st.size())
				return 0;
			return r=st.get(k-1);
	}
}
class PrimeK{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to find prime factors:");
		int a=sc.nextInt();
		System.out.println("Enter kth position:");
		int k=sc.nextInt();
		int res=iron.give(a,k);
		if(res==0)
			System.out.println("Out of range");
		else
		System.out.println("Kth prime factor:"+res);
	}
}