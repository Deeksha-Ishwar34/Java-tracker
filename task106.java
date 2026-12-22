public class task106 {
    public static void main(String[] args) {
        int[] arr={2,3,1,2,4,3};
        int target=7;
        minsub(arr,target);
    }
    public static void minsub(int [] arr, int target){
        int left=0;
        int winsum=0;
        int minsub=Integer.MAX_VALUE;;
        for(int right=0;right<arr.length;right++){
            winsum+=arr[right];
            while(winsum>=target){
                minsub=Math.min(minsub,right-left+1);
                winsum-=arr[left];
                left++;
            }
        }
        System.out.println(minsub);
    }
}
