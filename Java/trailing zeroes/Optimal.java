import java.util.*;
class Find{
		static int findZeroes(int m){
				int c=0;
				if(m<=4)
					return c;
				for(int i=5;m/i>=1;i=i*5)
					c=c+m/i;
				return c;
		}	
}

class Optimal{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check the number of trailing zeroes:");
		int a=sc.nextInt();
		int x=Find.findZeroes(a);
		System.out.println(x);
	}
}