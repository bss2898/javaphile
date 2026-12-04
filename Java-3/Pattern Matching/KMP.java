import java.util.*;
class KMP{

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String text=sc.next();
        String patt=sc.next();

        KMPSearch(text,patt);
    }

    static void KMPSearch(String text,String patt){
        int n=text.length();
        int m=patt.length();
        int lps[]=new int[m];
        lps=constructLPS(patt,m);

        int i=0,j=0;
        while(i<n){
            if(text.charAt(i)==patt.charAt(j)){
                i++;
                j++;
            }
            if(j==m){
                System.out.println("Match found at:"+(i-j));
                j=lps[j-1];
            }
            else if(i<n&&text.charAt(i)!=patt.charAt(j)){
                if(j!=0)
                    j=lps[j-1];
                else
                    i++;
            }
        }
    }
    static int[] constructLPS(String patt,int m){
        int lps[]=new int[m];
        int len=0,i=1;
        lps[0]=0;
        while(i<m){
            if(patt.charAt(i)==patt.charAt(len)){
                len++;
                lps[i]=len;
                i++;
            }
            else{
                if(len!=0)
                    len=lps[len-1];
                else{
                    lps[i]=0;
                    i++;
                }
            }
        }

        return lps;
    }
}