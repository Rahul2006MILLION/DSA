import java.util.Arrays;

public class K_Radius_Subarray_Averages {
    public static int[] check(int[] nums, int k){
        int window=(2*k)+1;
        int sum=0;
        int[] ans=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]=-1;
        }
        for(int i=0;i<window;i++){
            sum+=nums[i];
        }
        ans[k]=sum/window;

        for(int i=k+1;i<nums.length-k;i++){
            sum=sum+nums[i+k]-nums[i-k-1];
            ans[i]=sum/window;
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] d={7,4,3,9,1,8,5,2,6};
        int o=3;
        int[] c=check(d, o);
        System.out.println(Arrays.toString(c));
    }
    
}
