import java.util.*;

class Find012{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string with only 0,1,2");
		String str=sc.nextLine();
		find(str);
	}
	
	/*static void find(String s){
        int n=s.length();
        int minLen=Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                boolean has0=false, has1=false, has2=false;
                for(int k=i;k<=j;k++){
                    if(s.charAt(k)=='0') 
						has0=true;
                    else if(s.charAt(k)=='1') 
						has1=true;
                    else if(s.charAt(k)=='2')
						has2=true;
                }
                if(has0 && has1 && has2){
                    minLen=Math.min(minLen,j-i+1);
                }
            }
        }

        if(minLen==Integer.MAX_VALUE)
            System.out.println("No such window");
        else
            System.out.println(minLen);
    }*/
	static void find(String s){
        int n=s.length();
        int[] count=new int[3]; // count[0] -> '0', count[1] -> '1', count[2] -> '2'
        int left=0, minLen=Integer.MAX_VALUE;
        int unique=0;

        for(int right=0;right<n;right++){
            char c=s.charAt(right);
            if(c=='0' || c=='1' || c=='2'){
                int idx=c-'0';
                if(count[idx]==0) unique++;
                count[idx]++;
            }

            while(unique==3){
                minLen=Math.min(minLen,right-left+1);
                char leftChar=s.charAt(left);
                if(leftChar=='0' || leftChar=='1' || leftChar=='2'){
                    int idx=leftChar-'0';
                    count[idx]--;
                    if(count[idx]==0) unique--;
                }
                left++;
            }
        }

        if(minLen==Integer.MAX_VALUE)
            System.out.println("No such window");
        else
            System.out.println(minLen);
    }
}