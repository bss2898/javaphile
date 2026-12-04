import java.util.*;

class CatchT{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string for Police and Thieves");
		String str=sc.nextLine();
		char[] arr=str.toCharArray();
		System.out.println("Enter distance caught");
		int k=sc.nextInt();
		ArrayList<Integer> cop=new ArrayList<>();
		ArrayList<Integer> thief=new ArrayList<>();
		for(int i=0;i<arr.length;i++){
			if(arr[i]=='P')
				cop.add(i);
			else
				thief.add(i);
		}
		int i=0;
		int j=0;
		int count=0;
		
		while(i<cop.size()&&j<thief.size()){
			int dif=Math.abs(cop.get(i)-thief.get(j));
			if(dif<=k){
				i++;
				j++;
				count++;
			}
			else if(cop.get(i)<thief.get(j)){
				i++;
			}
			else 
				j++;
		}
		System.out.println("Thieves caught"+count);
	}
}
