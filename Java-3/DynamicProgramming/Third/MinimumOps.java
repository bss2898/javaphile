import java.util.*;
class MinimumOps
{
  public static void main(String[]args)
  { 
	Scanner sc=new Scanner(System.in);
	int N=sc.nextInt();
	if(N==1)return;
	int res=minops(N);
	System.out.println(res);
  }
  static int minops(int N){
	  if(N==1)
		  return 0;
	  if(N%3==0)
		  return 1+Math.min(minops(N/3),minops(N-1));
	  if(N%2==0)
		  return 1+Math.min(minops(N/2),minops(N-1));
	  
	  return 1+minops(N-1);

  }
  
 }
  