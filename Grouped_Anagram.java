import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Grouped_Anagram {
    public static List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> d=new HashMap<>();
        for(String s: strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);

            if(!d.containsKey(key)){
                d.put(key,new ArrayList<>());
            }
            d.get(key).add(s);



        }
        return new ArrayList<>(d.values());

        
    }
    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = groupAnagrams(strs);
        System.out.println(result);
    }
}
