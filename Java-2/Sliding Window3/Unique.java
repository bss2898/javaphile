import java.util.*;

class Unique{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String:");
		String str=sc.nextLine();
		find(str);
	}
	/*public static void find(String str){
		int n=str.length();
		int res=0;
		
		for(int i=0;i<n;i++){
			HashSet<Character> hs=new HashSet<>();
			for(int j=i;j<n;j++){
				if(hs.contains(str.charAt(j)))
                break;
				hs.add(str.charAt(j));
				res++;
			}
		}
		System.out.println(res);
	}*/
	public static void find(String str){
    int n=str.length();
    int res=0;
    boolean[] map=new boolean[26];
    int l=0,r=0;
    while(r<n){
        if(!map[str.charAt(r)-'a']){
            map[str.charAt(r)-'a']=true;
            res+=r-l+1;
            r++;
        }else{
            map[str.charAt(l)-'a']=false;
            l++;
        }
    }
    System.out.println(res);
}

}
