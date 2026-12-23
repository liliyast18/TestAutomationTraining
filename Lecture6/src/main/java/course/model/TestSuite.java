package course.model;

import java.util.ArrayList;
import java.util.List;

public class TestSuite {
    private final List<TestCase> testCases = new ArrayList<>();

    public void add(TestCase testCase) {
        testCases.add(testCase);
    }

    public int size() {
        return testCases.size();
    }

    public TestCase findByTitle(String title) {
        for (TestCase tc : testCases) {
            if (tc.getTitle().equals(title)) {
                return tc;
            }
        }
        return null;
    }
}
