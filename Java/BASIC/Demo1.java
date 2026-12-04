import java.util.*;

class Lcm{
	public static int lcmm(int a,int b,int div)
	{
		return (a*b)/div;
	}
}

class Gcd{
	public static int gcdd(int a,int b){
			while(a!=b){
					if(a>b)
						a=a-b;
					else
						b=b-a;
			}
			return a;
	}
}


class Demo1{
		public static void main(String [] args){
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter two numbers:");
			int a=sc.nextInt();
			int b=sc.nextInt();
			int res1=Gcd.gcdd(a,b);
			int res2=Lcm.lcmm(a,b,res1);
			System.out.println("LCM using GCD="+res2);
		}
}