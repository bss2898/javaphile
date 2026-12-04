import java.util.*;
class iron{
	public static int give(int n){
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
			return r=st.get(st.size()-1);
	}
}
class Prime4{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to find prime factors:");
		int a=sc.nextInt();
		int res=iron.give(a);
		System.out.println("Biggest prime factor:"+res);
	}
}