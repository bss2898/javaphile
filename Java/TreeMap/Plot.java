import java.util.*;

class Plot{
	public static void main(String args[]){
		TreeMap<Integer,Integer> Tm=new TreeMap<>(Collections.reverseOrder());
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size:");
		int n=sc.nextInt();
		int a[]=new int[n];
			System.out.print("Enter "+n+" numbers");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++){
			if(Tm.containsKey(a[i]))
				Tm.put(a[i],Tm.get(a[i])+1);
			else
				Tm.put(a[i],1);
		}
		System.out.println("In Descending order");
		Set<Integer> st=Tm.keySet();
		for(int x:st)
			System.out.println(x+" "+Tm.get(x));
		
	}
}