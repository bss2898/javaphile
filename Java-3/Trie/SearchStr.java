import java.util.*;
class TrieNode{
    TrieNode child[];
    int c;
    int lc;
    boolean isLeaf;
    TrieNode(){
        child=new TrieNode[26];
        isLeaf=false;
        c=0;
        lc=0;
    }
}
class Trie{
    TrieNode root;
    Trie(){
        root=new TrieNode();
    }
    void insert(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                curr.child[x-'a']=new TrieNode();
            }
            curr.child[x-'a'].c++;
            curr=curr.child[x-'a'];
        }
        curr.isLeaf=true;
        curr.lc++;
    }

    boolean search(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                return false;
            }
            curr=curr.child[x-'a'];
        }
        return curr.isLeaf;
    }
    boolean preSearch(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                return false;
            }
            curr=curr.child[x-'a'];
        }
        return true;
    }
    int strCount(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                return 0;
            }
            curr=curr.child[x-'a'];
        }
        if(!curr.isLeaf)
            return 0;
        return curr.lc;
    }
    int preCount(String str){
        TrieNode curr=root;
        for(char x:str.toCharArray()){
            if(curr.child[x-'a']==null){
                return 0;
            }
            curr=curr.child[x-'a'];
        }
        return curr.c;
    }
}



public class SearchStr{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Trie Dict=new Trie();

        while(true){
            System.out.println("Enter -1 to exit");
            System.out.println("1.Insert\n2.Search word\n3.Search Prefix\n4.Word Count\n5.Prefix count\n6.Repeat\nChoice:");
            int ch=sc.nextInt();
            if(ch==-1)
                break;
            switch(ch){
                case 1:
                    System.out.println("Enter word to insert:");
                    String str=sc.next().trim();
                    Dict.insert(str);
                    break;
                case 2:
                    System.out.println("Enter string to search:");
                    String str1=sc.next().trim();
                    boolean ans=Dict.search(str1);
                    if(ans)
                        System.out.println("String found!!");
                    else
                        System.out.println("String not found");
                    break;
                case 3:
                    System.out.println("Enter Prefix to Search:");
                    String str2=sc.next().trim();
                    boolean ans1=Dict.preSearch(str2);
                    if(ans1)
                        System.out.println("Prefix found!!");
                    else
                        System.out.println("Prefix not found");
                    break;
                case 4:
                    System.out.println("Enter String to Search:");
                    String str3=sc.next().trim();
                    int c1=Dict.strCount(str3);
                        System.out.println("Count:"+c1);  
                    break;
                case 5:
                    System.out.println("Enter Prefix to Search:");
                    String str4=sc.next().trim();
                    int c2=Dict.preCount(str4);
                        System.out.println("Count:"+c2);  
                    break;
                case -1:
                    break;
                default:continue;
            }
        }
    }
}