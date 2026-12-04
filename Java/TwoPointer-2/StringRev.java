import java.util.*;

class StringRev{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string with symbols:");
		String str=sc.next();
		char [] arr=new char[str.length()];
		int i=0;
		int j=str.length()-1;
		for(int k=0;k<str.length();k++){
				arr[k]=str.charAt(k);
		}
		while(i<j){
	
			if(isLetter(arr[i])&&isLetter(arr[j])){
					char temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
					i++;
					j--;
			}
			if(!(isLetter(arr[i])))
				i++;
			if(!(isLetter(arr[j])))
				j--;
		}
		System.out.println(new String(arr));
	}
	static boolean isLetter(char c){
        return Character.isLetter(c);
    }
}