import java.util.*;

class Distinct{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int k=sc.nextInt();
		if(k>n)return;
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
		find1(a,n,k);
	}
	/*public static void find(int a[],int n,int k){
		ArrayList<Integer> al=new ArrayList<>();
		for(int i=0;i<=n-k;i++){
			HashSet<Integer> hs=new HashSet<>();
			for(int j=i;j<i+k;j++){
				hs.add(a[j]); 
			}
			al.add(hs.size());
			
		}
		for(int x:al)
			System.out.print(x+" ");
	}*/
	public static void find1(int a[],int n,int k){
		int dis=0;
		int res[]=new int[n-k+1];
		HashMap<Integer,Integer> hm=new HashMap<>();
		for(int i=0;i<k;i++){
			hm.put(a[i],hm.getOrDefault(a[i],0)+1);
		}
		res[0]=hm.size();
		for(int i=k;i<n;i++){
			hm.put(a[i],hm.getOrDefault(a[i],0)+1);
			hm.put(a[i-k],hm.getOrDefault(a[i-k],0)-1);
			if(hm.get(a[i-k])==0)
				hm.remove(a[i-k]);
			res[i-k+1]=hm.size();
		}
		for(int x:res)
			System.out.print(x+" ");
	}
}
