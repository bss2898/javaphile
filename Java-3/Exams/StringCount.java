import java.util.Scanner;
import java.util.HashMap;
class StringCount{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		
		String str=sc.nextLine();
		
		if(str.equals("empty")){
            System.out.println("empty map");
            return;
        }
		
		String words[]=str.split("(\\n|\\t|\\s)+");
		
		HashMap<String,Integer> hm=new HashMap<>();
		for(String token:words){
			//System.out.print("["+token+"]"); 
			token=token.replaceAll("[^a-zA-Z0-9]","");
			if(token.length()>0){
				token=token.toLowerCase();
				hm.put(token,hm.getOrDefault(token,0)+1);
			}
		}
		for(String key:hm.keySet()){
			System.out.println(key+":"+hm.get(key));
		}
		
		
	}
}
