import java.util.*;
class SlideFullTM{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        if(k>n)return;
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
        minAmongMaximums(a,n,k);
    }
	static void add(TreeMap<Integer,Integer> tm,int x){
    tm.put(x,tm.getOrDefault(x,0)+1);
}
	static void remove(TreeMap<Integer,Integer> tm,int x){
		tm.put(x,tm.get(x)-1);
		if(tm.get(x)==0)
			tm.remove(x);
	}

    static void minAmongMaximums(int[] a,int n,int k){
    TreeMap<Integer,Integer> tm=new TreeMap<>();
    for(int i=0;i<k;i++)
        add(tm,a[i]);
    int ans=tm.lastKey();
    for(int i=k;i<n;i++){
        remove(tm,a[i-k]);
        add(tm,a[i]);
        ans=Math.min(ans,tm.lastKey());
    }
    System.out.println("Min:"+ans);
}






}
