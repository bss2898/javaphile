import java.util.Scanner;
import java.util.*;

class Lemonade{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter customer queue size and queue");
		int n=sc.nextInt();
		Queue<Integer> cust=new LinkedList<>();
		for(int i=0;i<n;i++)
			cust.add(sc.nextInt());
		
		int money[]=new int[3];
		for(int i=0;i<n;i++){
			int ch=cust.remove()-5;
			if(ch==0){
				money[0]++;
				continue;
			}
			else if(ch==5){
				if(money[0]>0){
					money[0]--;
					money[1]++;
					continue;
				}
				else
				{
					System.out.println("Failed");
					return;
				}
			}
			else{
				if(money[1]>0&&money[0]>0){
					money[1]--;
					money[0]--;
					money[2]++;
				}
				else if(money[0]>2){
					money[0]-=3;
					money[2]++;
				}
				else{
					System.out.println("Failed");
					return;
				}
			}
			
			
		}
		System.out.println("Successfully ChangeD!");
		
	}
}
