import org.junit.Test;
import static org.junit.Assert.*;

public class HighCoverageTest {
    
    @Test
    public void testSolution_Case1() {
        Solution sol = new Solution();
        String[] classroom1 = {"S"};
        assertEquals(0, sol.minMoves(classroom1, 5));
    }
    
    @Test
    public void testSolution_Case2() {
        Solution sol = new Solution();
        String[] classroom2 = {"S.L"};
        assertEquals(-1, sol.minMoves(classroom2, 1));
    }
    

    @Test
    public void testSolution_Case3() {
        Solution sol = new Solution();
        String[] classroom3 = {
            "SR.",
            "X.L"
        };
        assertTrue(sol.minMoves(classroom3, 2) > 0);
    }
}