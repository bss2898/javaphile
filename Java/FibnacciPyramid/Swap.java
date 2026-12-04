import java.util.*;

class Swap{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int n=sc.nextInt();
		int x=1;
		int y=2;
		int a[]=new int[n];
		System.out.println("Enter array:");
		for(int i=0;i<n;i++){
			a[i]=sc.nextInt();
		}
		while((x<n&&y<n)&&(x>0&&y>0)){
			if(a[y]==0&&a[y-1]!=0){
				int temp=a[x];
				a[x]=0;
				a[y]=temp;
				x--;
				y--;
			}
			else{
				x++;
				y++;
			}
		}
		for(int i=0;i<n;i++){
			System.out.println(a[i]);
		}
	}
	
}