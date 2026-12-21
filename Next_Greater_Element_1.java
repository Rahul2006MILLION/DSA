import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class Next_Greater_Element_1 {
    public static int[] check(int[] nums1, int[] nums2){
        HashMap<Integer,Integer> d=new HashMap<>();
        Stack<Integer> stk=new Stack<>();
        int[] res=new int[nums1.length];
        for(int i=0;i<nums2.length;i++){
            while(!stk.isEmpty() && nums2[i]>stk.peek()){
                int val=stk.pop();
                d.put(val,nums2[i]);
            }
            stk.add(nums2[i]);
        }
        for(int i=0;i<nums1.length;i++){
            if(d.containsKey(nums1[i])){
                res[i]=d.get(nums1[i]);
            }
            else{
                res[i]=-1;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        int[] n1={4,1,2};
        int[] n2={1,4,3,4,2};
        int[] r=check(n1, n2);
        System.out.println(Arrays.toString(r));
    }
    
}
