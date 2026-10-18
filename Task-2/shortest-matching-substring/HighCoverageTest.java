import org.junit.Test;
import static org.junit.Assert.*;

public class HighCoverageTest {
    
    @Test
    public void testSolution_Case1() {
        Solution sol = new Solution();
        assertEquals(-1, sol.shortestMatchingSubstring("xabxbyzab", "aba*b*c"));
    }
    
    @Test
    public void testSolution_Case2() {
        Solution sol = new Solution();
        assertEquals(-1, sol.shortestMatchingSubstring("abaxby", "aba*b*c"));
    }
    
    @Test
    public void testSolution_Case3() {
        Solution sol = new Solution();
        assertEquals(5, sol.shortestMatchingSubstring("xabaxbyc_ababc", "aba*b*c"));
    }
}