import java.util.*;

public class Loki{
	public static void main(String [] args){
		Scanner sc=new Scanner(System.in);
		HashMap<Integer,Integer> hm=new HashMap<>();
		System.out.println("Enter size of array");
		int n=sc.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
			a[i]=sc.nextInt();
		int rep=0;
		for(int i=0;i<n;i++){
			if(hm.containsKey(a[i])){
				hm.put(a[i],hm.get(a[i])+1);
			}
			else
				hm.put(a[i],1);
		}
		System.out.println("Enter K");
		int k=sc.nextInt();
		for(int i=0;i<n;i++){
			if(hm.containsKey(a[i])){
				if(hm.get(a[i])<=k)//Change <,> to get utmost and atleast
					System.out.println(a[i]);
					hm.remove(a[i]);
			}
		}
		
	}

}