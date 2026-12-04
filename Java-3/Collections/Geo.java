import java.util.*;
class Geo{
	//static Scanner sc=new Scanner(System.in);
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		HashMap<String,ArrayList<String>> hm=new HashMap<>();
		while(true){
			System.out.println("Enter country and respected no. of capitals and -1 to exit");
			String coun=sc.next();
			if(coun.equals("-1"))
				break;
			int nocaps=sc.nextInt();
			System.out.println("Enter "+coun+"'s "+nocaps+" capitals(winter capital first then summer)");
			
			ArrayList<String> capitals=new ArrayList<>();
			for(int i=0;i<nocaps;i++){
				String cap=sc.next();
				capitals.add(cap);
			}
			hm.put(coun,capitals);
		}
		while(true){
			System.out.println("Choose operations:\n1.Print all countries and their corresponding capitals\n2.Print capitals of a specific country\n3.Print all the countries have 2 capitals\n4.Print all the countries have 3 capitals\n5.Print countries that does not contain summer capital\n6.Print capitals of countries that starts with vowel ( all the capitals)\n7. Print summer capitals of countries that starts with vowel if any");
			int ch=sc.nextInt();
			switch(ch){
				case 1:printAll(hm);
				break;
				case 2:specCap(hm);
				break;
				case 3:twoCaps(hm);
				break;
				case 4:threeCaps(hm);
				break;
				case 5:noSummer(hm);
				break;
				case 6:stVowel(hm);
				break;
				case 7:summerVowel(hm);
				break;
				default:continue;
			}
		}
	}
	static void printAll(HashMap<String,ArrayList<String>> hm){
		Set<String> s1=hm.keySet();
		System.out.println("Countries and their capitals");
		for(String coun:s1){
			ArrayList<String> caps=hm.get(coun);
			System.out.print(coun+":");
			for(String x:caps)
				System.out.print(x+",");
			System.out.println();
		}
		System.out.println();
	}
	static void specCap(HashMap<String,ArrayList<String>> hm){
		System.out.println("Enter country");
		Scanner sc=new Scanner(System.in);
		String selCon=sc.nextLine();
		Set<String> s1=hm.keySet();
		System.out.println();
		boolean found=false;
		for(String coun:s1){
			if(coun.equals(selCon)){
				found=true;
				System.out.print(coun+"'s capital(s):");
				for(String caps:hm.get(coun)){
					System.out.print(caps+",");
				}
			}
		}
		if(!found){
			System.out.println("No such country found");	
		}
		System.out.println();
	}
	static void twoCaps(HashMap<String,ArrayList<String>> hm){
		System.out.println("Countries with two capitals are:\n");
	
		Set<String> s1=hm.keySet();
		
		boolean found=false;
		for(String coun:s1){
			ArrayList<String> caps=hm.get(coun);
			if(caps.size()==2){
				found=true;
				System.out.print(coun+":");
				for(String x:caps)
					System.out.print(x+",");
				System.out.println();
			}
		}
		if(!found)
			System.out.println("No such coutries exist in the list\n");
	}
	static void threeCaps(HashMap<String,ArrayList<String>> hm){
		System.out.println("Countries with three capitals are:\n");
	
		Set<String> s1=hm.keySet();
		
		boolean found=false;
		for(String coun:s1){
			ArrayList<String> caps=hm.get(coun);
			if(caps.size()==3){
				found=true;
				System.out.print(coun+":");
				for(String x:caps)
					System.out.print(x+",");
				System.out.println();
			}
		}
		if(!found)
			System.out.println("No such coutries exist in the list\n");
	}
	
	static void noSummer(HashMap<String,ArrayList<String>> hm){
		System.out.println("Countries with no summer capitals are:\n");
	
		Set<String> s1=hm.keySet();
		
		boolean found=false;
		for(String coun:s1){
			ArrayList<String> caps=hm.get(coun);
			if(caps.size()==1){
				found=true;
				System.out.print(coun+":");
				for(String x:caps)
					System.out.print(x+",");
				System.out.println();
			}
		}
		if(!found)
			System.out.println("No such coutries exist in the list\n");
	}
	static void stVowel(HashMap<String,ArrayList<String>> hm){
		System.out.println("Countries with vowels capitals are:\n");
	
		Set<String> s1=hm.keySet();
		boolean foundAll=false;//if nothing is found overall
		
		for(String coun:s1){
			ArrayList<String> caps=hm.get(coun);
				boolean found=false;
				ArrayList<String> al=new ArrayList<>();
				for(String x:caps){
					if(isVowel(x)){
						foundAll=true;
						found=true;
						al.add(x);
					}
				}
				if(found){
					System.out.print("\n"+coun+":");
					for(String x:al){
						System.out.print(x+",");
					}
				}
			
		}
		if(!foundAll)
			System.out.println("No such coutries exist in the list\n");
	}
	static boolean isVowel(String x){
		char[] vows={'a','e','i','o','u','A','E','I','O','U'};
		for(char v:vows){
			if(x.charAt(0)==v)
			return true;
		}
		return false;
	}
	static void summerVowel(HashMap<String,ArrayList<String>> hm){
		System.out.println("Countries with summer capitals with vowels are :\n");
	
		Set<String> s1=hm.keySet();
		boolean foundAll=false;
		
		for(String coun:s1){
			ArrayList<String> caps=hm.get(coun);
			boolean found=false;
			if(caps.size()>=2){
				found=true;
				ArrayList<String> al=caps;
				if(isVowel(al.get(1))){//Summer capitalll{
					foundAll=true;
					System.out.println(coun+":"+caps.get(1));
				}
			}	
		}
		if(!foundAll)
			System.out.print("NO such countries\n");
	}
}