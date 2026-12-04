import java.util.*;

class Klog{
	public static void main(String args[]){
		TreeMap<String,Double> Tm=new TreeMap<>(Collections.reverseOrder());
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size:");
		int n=sc.nextInt();
		
		System.out.println("Enter name and CGPA");
		for(int i=0;i<n;i++){
			System.out.print("Name:");
			String name=sc.next();

			System.out.print("CGPA: ");
			double c=sc.nextDouble();
			Tm.put(name,c);
		}
		
		
			System.out.println(Tm);
		
	}
}