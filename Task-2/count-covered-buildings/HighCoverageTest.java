import org.junit.Test;
import static org.junit.Assert.*;

public class HighCoverageTest {
    
    @Test
    public void testSolution_Case1() {
        Solution sol = new Solution();
        int[][] b1 = {
            {0, 2}, {5, 2},
            {2, 0}, {2, 4},
            {2, 2},
            {1, 2},
            {3, 2},
            {3, 0}
        };
        assertTrue(sol.countCoveredBuildings(5, b1) > 0);
    }
    
    @Test
    public void testSolution_Case2() {
        Solution sol = new Solution();
        int[][] b2 = {{0, 0}};
        assertEquals(0, sol.countCoveredBuildings(1, b2));
    }
    
}