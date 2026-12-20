import java.util.HashSet;

public class Minimize_String_Length {
    public static int check(String s){
        HashSet<Character> seen=new HashSet<>();
        for(int i=0;i<s.length();i++){
            seen.add(s.charAt(i));

        }
        return seen.size();
    }
    public static void main(String[] args) {
        String x="aaabc";
        int r=check(x);
        System.out.println(r);
    }
    
}
