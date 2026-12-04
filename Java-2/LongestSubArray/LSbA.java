import java.util.*;

class LSbA{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int target=sc.nextInt();
        //if(k>n)return;
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();

		Map<Integer,Integer> hm=new HashMap<>();
		int csum=0;
		int res=0;
		int st=0,end=0;
		for(int i=0;i<n;i++){
			csum+=a[i];
			if(csum==target){
				res=i+1;
				st=0;    
				end=i;
			}
			else if(hm.containsKey(csum-target)){
				int len=i-hm.get(csum-target);
				if(len>res){
					res=len;
					st=hm.get(csum-target)+1;
					end=i;
				}
			}
			if(!hm.containsKey(csum))
				hm.put(csum,i);
		}
		System.out.println(res);
		for(int k=st;k<=end;k++)
			System.out.print(a[k]+" ");
		
	}
}