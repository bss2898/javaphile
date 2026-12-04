import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;


class Prac{   
	public static void main(String args[]){
		HashMap<Integer,Integer> rec=new HashMap<>();
		int n;
		Scanner sc=new Scanner(System.in);
		//System.out.println("Enter the number of students:");
		n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter repeated values");
		for(int i=0;i<n;i++)
			a[i]=sc.nextInt();
		for(int i=0;i<n;i++){
				if(!rec.containsKey(a[i]))
					rec.put(a[i],1);
				else
					rec.put(a[i],rec.get(a[i])+1);
		}
		/*for(int i=0;i<n;i++){
			int key=sc.nextInt();
			double val=sc.nextDouble();
			rec.put(key,val);
		}*/
		System.out.println("(key---value):");
		/*Set<Integer> retr=rec.keySet();
		for(Integer x:retr){
				System.out.println(x+"      "+rec.get(x));
		}*/
		/*for(Map.Entry<Integer,String>e:rec.entrySet()){
			Integer key=(Integer)e.getKey();
			String value=(String)e.getValue();
			System.out.println(key+"      "+value);
		}*/
		Set<Integer> retr=rec.keySet();
		for(int i=0;i<n;i++){
				if(rec.containsKey(a[i])){
				System.out.println(a[i]+"      "+rec.get(a[i]));
						rec.remove(a[i]);
				}
				
		}	
	}
	
}