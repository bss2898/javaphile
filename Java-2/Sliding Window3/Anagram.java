import java.util.*;

class Anagram{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter two strings");
		String p=sc.nextLine();
		String q=sc.nextLine();
		find(p,q);
	}
		
	/*public static void find(String s,String p){
    int n=s.length(),m=p.length();
    if(m>n){
        System.out.println("[]");
        return;
    }

    int[] pc=new int[26];
    for(char c:p.toCharArray())pc[c-'a']++;

    ArrayList<Integer> res=new ArrayList<>();

    for(int i=0;i<=n-m;i++){
        int[] sc=new int[26];
        for(int j=i;j<i+m;j++)
            sc[s.charAt(j)-'a']++;
        if(Arrays.equals(sc,pc))
            res.add(i);
    }
    System.out.println(res);
}
*/
	public static void find(String s,String p){
    int n=s.length(),m=p.length();
    if(m>n){
        System.out.println("[]");
        return;
    }

    int[] freq=new int[26];
    for(char c:p.toCharArray())freq[c-'a']++;

    int l=0,count=m;
    ArrayList<Integer> res=new ArrayList<>();

    for(int r=0;r<n;r++){
        if(freq[s.charAt(r)-'a']-- >0)count--;
        if(r-l+1==m){
            if(count==0)res.add(l);
            if(freq[s.charAt(l)-'a']++ >=0)count++;
            l++;
        }
    }
    System.out.println(res);
	}

}