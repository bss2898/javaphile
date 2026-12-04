import java.util.Scanner;
import java.util.HashMap;
class LongestSub{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of elements");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter Atmost frequency");
		int k=sc.nextInt();
		int res=findLen(arr,k);
		System.out.println("Maximum length of sub array:"+res);
	}
	static int findLen(int arr[],int k){
		HashMap<Integer,Integer> hm=new HashMap<>();
		int l=0;
		int r=arr.length-1;
		int len=arr.length;
		int ol=0;
		int or=arr.length-1;
		for(int i=0;i<len;i++){
			hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
		}
		while(l<=r){
			if(hm.get(arr[l])>k){
				ol=l;
				hm.put(arr[l],hm.get(arr[l])-1);
				l++;
				continue;
			}
			if(hm.get(arr[r])>k){
				or=r;
				hm.put(arr[r],hm.get(arr[r])-1);
				r--;
				continue;
			}
			l++;
		}
		int max1=or-ol;
		hm.clear();
		for(int i=0;i<len;i++){
			hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
		}
		l=0;
		r=arr.length-1;
		ol=0;
		or=len-1;
		while(l<=r){
			if(hm.get(arr[l])>k){
				ol=l;
				hm.put(arr[l],hm.get(arr[l])-1);
				l++;
				continue;
			}
			if(hm.get(arr[r])>k){
				or=r;
				hm.put(arr[r],hm.get(arr[r])-1);
				r--;
				continue;
			}
			r--;
		}
		int max2=or-ol;
		return Math.min(max1,max2);
	}
}
		