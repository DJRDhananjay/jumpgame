public class Main
{
	public static void main(String[] args) {
	int nums[]={1,2,4,1,3};
	int farthest=0;
	for (int i=0;i<nums.length;i++){
	    if(i>farthest){
	        System.out.print(false);
	        return;
	    }
	    farthest=Math.max(farthest,i+nums[i]);
	}
	System.out.print(true);
			}
}
