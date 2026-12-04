import java.util.*;

class Tail{
	public static void main(String args[]){
		HashMap<Integer,Integer> Hs=new HashMap<>();
		int n;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of elements");
		n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter values:");
		for(int i=0;i<n;i++)
			a[i]=sc.nextInt();
		for(int i=0;i<n;i++){
			if(Hs.containsKey(a[i]))
				Hs.put(a[i],Hs.get(a[i])+1);
			else
				Hs.put(a[i],1);
		}
		for(Map.Entry<Integer,Integer>e:Hs.entrySet()){
			Integer key=(Integer)e.getKey();
			Integer value=(Integer)e.getValue();
			if(value==2)
			System.out.println(key);
		}	
	}
}