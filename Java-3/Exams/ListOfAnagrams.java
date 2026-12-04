import java.util.Scanner;
import java.util.HashMap;
import java.util.ArrayList;

import java.util.Arrays;
import java.util.List;

class ListOfAnagrams{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of strings");
		int n=sc.nextInt();
		String consumed=sc.nextLine();
		String str[]=new String[n];
		for(int i=0;i<n;i++){
			str[i]=sc.nextLine();
		}
		find(str);
	}
	static void find(String strs[]){
		List<List<String>> al1=new ArrayList<>();
        HashMap<String,ArrayList<String>> hm=new HashMap<>();

        for(int i=0;i<strs.length;i++){
            char arr[]=strs[i].toCharArray();
            Arrays.sort(arr);
            String key=new String(arr);
            if(hm.containsKey(key)){
                ArrayList<String> temp=hm.get(key);
                temp.add(strs[i]);
                hm.put(key,temp);
            }
            else{
                ArrayList<String> al=new ArrayList<>();
                al.add(strs[i]);
                hm.put(key,al);
            }
        }
        for(String str1:hm.keySet()){
            al1.add(hm.get(str1));
        }
		//List printing
		for(List<String> temp:al1){
			System.out.println();
				System.out.print(temp);
		}
		
	}
}