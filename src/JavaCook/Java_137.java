package JavaCook;

/**
 * @author ArtistS
 * @tag
 * @prb
 * @TimeComplexity
 * @SpaceComplexity
 */
public class Java_137{
    /**
     * @TimeComplexity O(n)
     * @SpaceComplexity O(1)
     */
    public int singleNumber_google_l4(int[] nums) {
        int res = 0;

        for(int i = 0; i <32; i++){
            int count = 0;
            for(int num : nums){
                count += (num >>> i) & 1;
            }

            if(count % 3 != 0){
                res |= (1 << i);
            }
        }

        return res;
    }
}