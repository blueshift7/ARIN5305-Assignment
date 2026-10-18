//java -ea -classpath "C:\Users\ASUS\Downloads\randoop-all-4.3.4.jar";./ randoop.main.Main gentests --testclass=Solution --time-limit=10 --output-limit=10 --literals-file=dict.txt
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({ RegressionTest0.class })
public class RegressionTest {
}

