//java -ea -classpath "C:\Users\ASUS\Downloads\randoop-all-4.3.4.jar";./ randoop.main.Main gentests --testclass=Solution --time-limit=15 --output-limit=10 --literals-file=dict.txt --literals-level=ALL --forbid-null=true --null-ratio=0
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({ RegressionTest0.class })
public class RegressionTest {
}

