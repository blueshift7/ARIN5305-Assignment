//java -ea -classpath ""C:\Users\ASUS\Downloads\randoop-all-4.3.4.jar"";./ randoop.main.Main gentests --testclass=Solution --time-limit=60 --output-limit=10
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({ RegressionTest0.class })
public class RegressionTest {
}

