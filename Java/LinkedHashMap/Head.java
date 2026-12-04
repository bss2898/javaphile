import java.util.*;

class Head{
	public static void main(String args[]){
		LinkedHashMap<Integer,Integer> Lhm=new LinkedHashMap<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size:");
		int n=sc.nextInt();
		int a[]=new int[n];
			System.out.print("Enter "+n+" elements");
		for(int i=0;i<n;i++)
			a[i]=sc.nextInt();
		for(int i=0;i<n;i++){
			if(Lhm.containsKey(a[i]))
				Lhm.put(a[i],Lhm.get(a[i])+1);
			else
				Lhm.put(a[i],1);
		}
		Set<Integer> st=Lhm.keySet();
			for(int x:st)
				System.out.println(x+" "+Lhm.get(x));
	}
}