import java.util.*;

class Mice{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of holes and positions");
		int ho=sc.nextInt();
		int holes[]=new int[ho];
		for(int i=0;i<ho;i++)
			holes[i]=sc.nextInt();
		System.out.println("Enter rat positions");
		int rats[]=new int[ho];
		for(int i=0;i<ho;i++)
			rats[i]=sc.nextInt();
		
		Arrays.sort(holes);
		Arrays.sort(rats);
		
		int largest=0;
		for(int i=0;i<ho;i++){
			int gap=Math.abs(holes[i]-rats[i]);
			if(gap>largest)
				largest=gap;
		}
		System.out.println("Time taken:"+largest);
		
	}
}

