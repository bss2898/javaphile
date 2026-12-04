import java.util.*;

class Unique2{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String:");
		String str=sc.nextLine();
		int x=find(str);
		System.out.println(x);
	}
	
/*public static int find(String s){
    int n=s.length();
    int ans=0;
    for(int i=0;i<n;i++){
        boolean[] seen=new boolean[26];
        for(int j=i;j<n;j++){
            int idx=s.charAt(j)-'a';
            if(seen[idx])break;
            seen[idx]=true;
            ans=Math.max(ans,j-i+1);
        }
    }
    System.out.println(ans);
	return 0;
}*/

/*public static int find(String s){
    int n=s.length();
    int ans=0;
    for(int i=0;i<n;i++){
        HashMap<Character,Boolean> map=new HashMap<>();
        for(int j=i;j<n;j++){
            char c=s.charAt(j);
            if(map.containsKey(c))break;
            map.put(c,true);
            ans=Math.max(ans,j-i+1);
        }
    }
    return ans;
}
*/
/*public static int find(String s){
    int n=s.length();
    boolean[] seen=new boolean[26];
    int l=0,ans=0;
    for(int r=0;r<n;r++){
        while(seen[s.charAt(r)-'a']){
            seen[s.charAt(l)-'a']=false;
            l++;
        }
        seen[s.charAt(r)-'a']=true;
        ans=Math.max(ans,r-l+1);
    }
    return ans;
}
*/

public static int find(String s){
    HashMap<Character,Integer> map=new HashMap<>();
    int l=0,ans=0;
    for(int r=0;r<s.length();r++){
        char c=s.charAt(r);
        if(map.containsKey(c)&&map.get(c)>=l){
            l=map.get(c)+1;
        }
        map.put(c,r);
        ans=Math.max(ans,r-l+1);
    }
    return ans;
}


}