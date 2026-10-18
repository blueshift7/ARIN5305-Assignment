import org.junit.Test;
import static org.junit.Assert.*;

public class HighCoverageTest {
    @Test
    public void testSolution() {
        Solution sol = new Solution();
        
        int[] nums1 = {10, 100, 1000};
        assertEquals(0, sol.minSwaps(nums1));
        
        int[] nums2 = {99, 12, 34};
        assertTrue(sol.minSwaps(nums2) > 0);
        
        int[] nums3 = {33, 15, 51, 24, 42};
        assertTrue(sol.minSwaps(nums3) > 0);
    }
}