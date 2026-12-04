import java.util.Scanner;
class SlidDis{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        if(k>n)return;
		int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
		int res[]=new int[n-k+1];
		
		for(int i=0;i<n-k;i++){
			HashSet<Integer> hs=new HashSet<>();
			for(int j=i+1;j<i+k;j++){
				hs.add(a[j]);
			}
			res[i]=hs.size();
		}
		for(int x:hs)
			System.out.print(x+" ");
	}
}