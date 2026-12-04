import java.util.Scanner;

class Candy{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of children");
		int n=sc.nextInt();
		int child[]=new int[n];
		System.out.println("Enter ratings");
		for(int i=0;i<n;i++){
			child[i]=sc.nextInt();
		}
		int max=find(n,child);
		System.out.println("Maximum candies acquired by children are:\n"+max);
	}
	static int find(int n,int child[]){
		int lc=1;
		//int cc=lc;
		int max=0;
		if(child[0]>child[1]){
			lc=2;
			max+=2;
			System.out.print(lc+" ");
		}
		else{
			lc=1;
			max++;
			System.out.print(lc+" ");
		}
		lc=1;
		for(int i=1;i<n-1;i++){
			if(child[i-1]<child[i]&&child[i]>child[i+1]){
				lc++;
				max=max+lc;
				System.out.print(lc+" ");
				lc=1;
			}
			else if(child[i]<child[i+1]&&child[i]>child[i-1]){
				lc++;
				System.out.print(lc+" ");
				max+=lc;
			}
			else if(child[i]<child[i+1]&&child[i]<child[i-1]){//child[i]>child[i+1]
				lc=1;
				System.out.print(lc+" ");
				max+=lc;
			}
			else if(child[i+1]==child[i]){
				System.out.print(lc+" ");
				max+=lc;
			}
			else{
				lc++;
				System.out.print(lc+" ");
				max+=lc;
			}
		}
		if(child[n-1]<child[n-2]){
			lc=1;
			System.out.print(lc+" ");
			max+=1;
		}
		else{
			lc++;
			System.out.print(lc+" ");
			max+=lc;
		}
		return max;
	}
}

