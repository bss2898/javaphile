import java.util.*;
class SlideFullDQ{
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
	static int minAmongMaximums(int[] a,int n,int k){
    Deque<Integer> maxD=new ArrayDeque<>();
    int ans=Integer.MAX_VALUE;
    for(int i=0;i<n;i++){
        while(!maxD.isEmpty()&&maxD.peekFirst()<=i-k)
            maxD.pollFirst();
        while(!maxD.isEmpty()&&a[maxD.peekLast()]<=a[i])
            maxD.pollLast();
        maxD.offerLast(i);
        if(i>=k-1)
            ans=Math.min(ans,a[maxD.peekFirst()]);
    }
   
	System.out.println(ans);return 0;
}





}
