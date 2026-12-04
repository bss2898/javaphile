import java.util.*;

class Acts{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of activities");
		int n=sc.nextInt();
		System.out.println("Enter start and finish times");
		int start[]=new int[n];
		int fin[]=new int[n];
		for(int i=0;i<n;i++){
			start[i]=sc.nextInt();
			fin[i]=sc.nextInt();
		}
		maxAct(start,fin,n);
	}	
	public static void maxAct(int start[],int fin[],int n){
		int acts[][]=new int[n][2];
		for(int i=0;i<n;i++){
			acts[i][0]=start[i];
			acts[i][1]=fin[i];
		}
		Arrays.sort(acts,(x,y)->x[1]-y[1]);
		int ans=1;
		int j=0;
		for(int i=1;i<n;i++){
			if(acts[i][0]>acts[j][1]){
				ans++;
				j=i;
			}
		}
		System.out.println("Max activities can be performed:"+ans);
	}
}
