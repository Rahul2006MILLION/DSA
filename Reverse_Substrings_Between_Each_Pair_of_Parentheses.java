import java.util.Stack;

public class Reverse_Substrings_Between_Each_Pair_of_Parentheses {
    public static String check(String s){
        //s = "(u(love)i)"
        Stack<Character> stk=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=')'){
                stk.add(s.charAt(i));
            }
            else{
                StringBuilder cur=new StringBuilder();
                while(!stk.isEmpty() && stk.peek()!='('){
                    cur.append(stk.pop());
                }
                stk.pop(); //(
                for (int j = 0; j < cur.length(); j++) {
                    stk.push(cur.charAt(j));
                }

            }
        }
        StringBuilder ans = new StringBuilder();

        for (char c : stk) {
            ans.append(c);
        }
        return ans.toString();
    }
    public static void main(String[] args) {
        String s = "(u(love)i)";
        String h=check(s);
        System.out.println(h);
    }
    
}
