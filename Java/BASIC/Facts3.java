import java.util.*;
class Glass{
	public static ArrayList<Integer> give(int n){
		ArrayList<Integer> res=new ArrayList<>();
		for(int i=1;i*i<=n;i++){
			if(n%i==0){
				res.add(i);
				if(n/i!=i)
				res.add(n/i);
			}
		}
		return res;
	}
}

class Facts3{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number to find factors");
		int a=sc.nextInt();

		ArrayList<Integer> res=Glass.give(a);
		for(int i=0;i<res.size();i++)
			System.out.print(" "+res.get(i));

	}
}