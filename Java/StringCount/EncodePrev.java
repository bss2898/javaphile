import java.util.*;

class EncodePrev{
	public static void main(String args[]){	
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		//StringBuilder sb=new StringBuilder();
		char[] arr=s.toCharArray();
		for(int i=0;i<arr.length;i++){
			char x=arr[i];
            if(Character.isLowerCase(x)){
                if(x=='a'&&i%2==0)
					arr[i]='z';
                else if(x=='z'&&i%2==1)
					arr[i]='a';
                else if(i%2==0)
					arr[i]=(char)(x-1);
                else 
					arr[i]=(char)(x+1);
            }
            else if(Character.isUpperCase(x)){
                if(x=='A'&&i%2==0)
					arr[i]='Z';
                else if(x=='Z'&&i%2==1)
					arr[i]='A';
                else if(i%2==0)
					arr[i]=(char)(x-1);
                else 
					arr[i]=(char)(x+1);
            }
		}
		for(int i=0;i<arr.length;i++)
			System.out.print(arr[i]+"  ");
	}
}