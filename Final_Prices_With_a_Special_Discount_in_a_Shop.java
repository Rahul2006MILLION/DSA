import java.util.Arrays;
import java.util.Stack;

public class Final_Prices_With_a_Special_Discount_in_a_Shop {
    public static int[] check(int[] prices){
        Stack<Integer> stk=new Stack<>();
        for(int i=0;i<prices.length;i++){
            while(!stk.isEmpty() && prices[i]<=prices[stk.peek()]){
                int idx=stk.pop();
                prices[idx]=prices[idx]-prices[i];
            }
            stk.add(i);
        }
        return prices;
    }
    public static void main(String[] args) {
        int[] p={8,4,6,2,3};
        int[] r=check(p);
        System.out.println(Arrays.toString(r));
    }
    
}
