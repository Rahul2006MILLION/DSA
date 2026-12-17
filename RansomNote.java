import java.util.HashMap;

public class RansomNote {
    public static boolean check(String ransomNote, String magazine){
        HashMap<Character,Integer> d=new HashMap<>();
        for(int i=0;i<magazine.length();i++){
            if(!d.containsKey(magazine.charAt(i))){
                d.put(magazine.charAt(i),1);
    
            }
            else{
                d.put(magazine.charAt(i),d.get(magazine.charAt(i))+1);
            }
        }
        for(int i=0;i<ransomNote.length();i++){
            if(!d.containsKey(ransomNote.charAt(i)) || d.get(ransomNote.charAt(i))==0){
                return false;
            }
            d.put(ransomNote.charAt(i),d.get(ransomNote.charAt(i))-1);
        }
        return true;
    }
    public static void main(String[] args) {
        String ransomNote = "aa";
        String magazine = "aab";
        boolean h=check(ransomNote, magazine);
        System.out.println(h);
    }
    
}
