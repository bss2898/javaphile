import java.util.*;

public class MostAnagrams{
    
    public static String wordWithMostAnagrams(String sentence) {
        String[] words = sentence.split("\\s+");
        Map<String, List<String>> map = new HashMap<>();
        
        for(String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            map.putIfAbsent(sorted, new ArrayList<>());
            map.get(sorted).add(word);
        }
        
        String result = "";
        int maxAnagrams = 0;
        
        for(List<String> list : map.values()) {
            if(list.size() > maxAnagrams) {
                maxAnagrams = list.size();
                result = list.get(0);
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();
        
        String ans = wordWithMostAnagrams(sentence);
        System.out.println("Word with most anagrams: " + ans);
    }
}
