import java.util.*;

class Count{
	public static void main(String args[]){
			Scanner sc=new Scanner(System.in);
			LinkedHashMap<Character,Integer> lhm=new LinkedHashMap<>();
			System.out.println("Enter string:");
			String str=sc.nextLine();
			str.toLowerCase();
			char arr[]=str.toCharArray();
			for(int i=0;i<arr.length;i++){
					if(!lhm.containsKey(arr[i]))
						lhm.put(arr[i],1);
					else
						lhm.put(arr[i],lhm.get(arr[i])+1);
			}
			for(char x:arr)
				if(!visited[
				System.out.println(x+":"+lhm.get(x));
	}
}