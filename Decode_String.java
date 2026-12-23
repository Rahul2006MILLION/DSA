import java.util.Stack;

public class Decode_String {
    public static String check(String s){
        //s = "10[a]2[bc]"
        Stack<Character> stk = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=']'){
                stk.add(s.charAt(i));
            }
            else{
                String cur="";
                while(!stk.isEmpty() && stk.peek()!='['){
                    cur=stk.pop()+cur;
                }
                stk.pop();
                String num = "";

                while (!stk.isEmpty() && Character.isDigit(stk.peek())) {
                    num = stk.pop() + num;
                }

                // Repeat the substring
                String repeated = cur.repeat(Integer.parseInt(num));

                // Push characters back into stack
                for (int j = 0; j < repeated.length(); j++) {
                    stk.push(repeated.charAt(j));
                }
            }
        }

        // Convert stack into final String
        StringBuilder result = new StringBuilder();

        for (char c : stk) {
            result.append(c);
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(check("3[a2[c]]"));
    }
}
