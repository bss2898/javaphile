import java.util.*;

class Remain{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int k=sc.nextInt();//Target here
		//if(k>n)return;
        //int u=sc.nextInt();
		int a[]=new int[n];
        
		for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
		
		longestSubarrayElements(a,n,k);
	}
	static void longestSubarrayElements(int a[],int n,int target){
	Map<Integer,Integer> hm=new HashMap<>();
	int csum=0,res=0,end=-1;

	for(int i=0;i<n;i++){
		csum+=a[i];

		if(csum==target){
			if(i+1>res){
				res=i+1;
				end=i;
			}
		}
		else if(hm.containsKey(csum-target)){
			int len=i-hm.get(csum-target);
			if(len>res){
				res=len;
				end=i;
			}
		}

		if(!hm.containsKey(csum))
			hm.put(csum,i);
	}

	if(res==0)
		return;

	for(int i=end-res+1;i<=end;i++)
		System.out.print(a[i]+" ");
}

	/*static void longestSubarrayElements(int a[],int n,int target){
	int maxLen=0,start=-1;

	for(int i=0;i<n;i++){
		int sum=0;
		for(int j=i;j<n;j++){
			sum+=a[j];
			if(sum==target&&j-i+1>maxLen){
				maxLen=j-i+1;
				start=i;
			}
		}
	}

	if(start==-1)
		return;

	for(int i=start;i<start+maxLen;i++)
		System.out.print(a[i]+" ");
}

	/*static void longestSubarraySum(int a[],int n,int target){
	Map<Integer,Integer> hm=new HashMap<>();
	int csum=0,res=0;

	for(int i=0;i<n;i++){
		csum+=a[i];

		if(csum==target)
			res=i+1;
		else if(hm.containsKey(csum-target)){
			int len=i-hm.get(csum-target);
			if(len>res)
				res=len;
		}

		if(!hm.containsKey(csum))
			hm.put(csum,i);
	}
	System.out.println("result:"+res);
}

	/*static void longestSubarraySum(int a[],int n,int target){
	int max=0;
	for(int i=0;i<n;i++){
		int sum=0;
		for(int j=i;j<n;j++){
			sum+=a[j];
			if(sum==target&&j-i+1>max)
				max=j-i+1;
		}
	}
	System.out.println("Max window length:"+max);
}

	
	/*static void subarraySumAtLeastUDistinct(int a[],int n,int k,int u){
	HashMap<Integer,Integer> map=new HashMap<>();
	int sum=0,l=0;

	for(int r=0;r<n;r++){
		sum+=a[r];
		map.put(a[r],map.getOrDefault(a[r],0)+1);

		if(r-l+1>k){
			sum-=a[l];
			map.put(a[l],map.get(a[l])-1);
			if(map.get(a[l])==0)
				map.remove(a[l]);
			l++;
		}

		if(r-l+1==k&&map.size()>=u)
			System.out.print(sum+" ");
	}
}

	
	/*static void subarraySumAtLeastUDistinct(int a[],int n,int k,int u){
	for(int i=0;i<=n-k;i++){
		int sum=0,distinct=0;
		boolean[] seen=new boolean[k];

		for(int j=i;j<i+k;j++){
			boolean found=false;
			for(int x=i;x<j;x++){
				if(a[x]==a[j]){
					found=true;
					break;
				}
			}
			if(!found)
				distinct++;
			sum+=a[j];
		}

		if(distinct>=u)
			System.out.print(sum+" ");
	}
}

	/*static void distinctSubarraySums(int a[],int n,int k){
	HashMap<Integer,Integer> map=new HashMap<>();
	int sum=0,l=0;

	for(int r=0;r<n;r++){
		sum+=a[r];
		map.put(a[r],map.getOrDefault(a[r],0)+1);

		if(r-l+1>k){
			sum-=a[l];
			map.put(a[l],map.get(a[l])-1);
			if(map.get(a[l])==0)
				map.remove(a[l]);
			l++;
		}

		if(r-l+1==k&&map.size()==k)
			System.out.print(sum+" ");
	}
}

	
	/*static void distinctSubarraySums(int a[],int n,int k){
	for(int i=0;i<=n-k;i++){
		boolean ok=true;
		int sum=0;
		for(int j=i;j<i+k;j++){
			for(int x=j+1;x<i+k;x++){
				if(a[j]==a[x]){
					ok=false;
					break;
				}
			}
			if(!ok)break;
			sum+=a[j];
		}
		if(ok)
			System.out.print(sum+" ");
	}
}*/

	
	/*static void firstNeg(int a[],int n,int k){
		int res[]=new int[n-k+1];
		for(int i=0;i<=n-k;i++){
			int found=0;
			for(int j=i;j<i+k;j++){
				if(a[j]<0){
					found=a[j];
					break;
				}	
			}
			res[i]=found;
			
		}
		for(int x:res)
			System.out.print(x+" ");
	}*/
	/*static void firstNeg(int a[],int n,int k){
		int res[]=new int[n-k+1];
		Deque<Integer> dq=new ArrayDeque<>();

		for(int i=0;i<k;i++){
			if(a[i]<0)
				dq.addLast(i);
		}

		res[0]=dq.isEmpty()?0:a[dq.peekFirst()];

		for(int i=k;i<n;i++){
			while(!dq.isEmpty()&&dq.peekFirst()<=i-k)
				dq.removeFirst();

			if(a[i]<0)
				dq.addLast(i);

			res[i-k+1]=dq.isEmpty()?0:a[dq.peekFirst()];
		}

		for(int x:res)
			System.out.print(x+" ");
	}*/
	/*static void maxDistinctSum(int a[],int n,int k){
	int max=0;
	for(int i=0;i<=n-k;i++){
		int sum=0;
		boolean ok=true;
		for(int j=i;j<i+k;j++){
			for(int x=j+1;x<i+k;x++){
				if(a[j]==a[x]){
					ok=false;
					break;
				}
			}
			if(!ok)break;
			sum+=a[j];
		}
		if(ok&&sum>max)
			max=sum;
	}
	System.out.print(max);
}*/
	/*static void maxDistinctSum(int a[],int n,int k){
	HashMap<Integer,Integer> map=new HashMap<>();
	int sum=0,max=0,l=0;

	for(int r=0;r<n;r++){
		sum+=a[r];
		map.put(a[r],map.getOrDefault(a[r],0)+1);

		if(r-l+1>k){
			sum-=a[l];
			map.put(a[l],map.get(a[l])-1);
			if(map.get(a[l])==0)
				map.remove(a[l]);
			l++;
		}

		if(r-l+1==k&&map.size()==k)
			if(sum>max)
				max=sum;
	}

	System.out.print(max);
}*/


}
