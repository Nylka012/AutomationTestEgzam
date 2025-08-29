
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        PositiveLoginTest.class,
        NegativeLoginTest.class,
        PositiveRegistrationTest.class,
        NegativeRegistrationTest.class,
        PositiveNewRecordTest.class,
        NegativeNewRecordTest.class,
        PositiveRecordSearchTest.class,
        NegativeRecordSearchTest.class,
        PositiveLogoutTest.class
})
public class AllTestsSuite {
}
