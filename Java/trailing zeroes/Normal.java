import java.util.*;
class Find{
		static long fact(int n){
				long f=1;
				for(int i=1;i<=n;i++){
						f=f*i;
				}
				return f;
		}
		static int findZeroes(int m){
				long ans=fact(m);
				int c=0;
				while(ans%10==0){
						c++;
						ans=ans/10;
				}
				return c;
		}	
}

class Normal{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to check the number of trailing zeroes:");
		int a=sc.nextInt();
		int x=Find.findZeroes(a);
		System.out.println(x);
	}
}