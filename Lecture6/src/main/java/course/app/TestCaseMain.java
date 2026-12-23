package course.app;

import course.model.*;

import java.util.Random;

import course.model.TestSuite;
import course.model.TestCase;

import course.model.DetailedPrinter;
import course.model.ResultPrinter;
import course.model.ShortPrinter;

public class TestCaseMain {
    public static void main(String[] args) {
        Random random = new Random();
        TestCase tc1 = new TestCase(1, "Login with valid credentials");
        TestCase tc2 = new TestCase(2, "Login with wrong password");
        TestCase tc3 = new TestCase(3, "Logout");
        TestCase tc4 = new TestCase(4, "Reset password");
        TestCase tc5 = new TestCase(5, "Search");
//          System.out.println(tc1.getId());
//          System.out.println(tc1.getTitle());
//          System.out.println(tc1.getStatus());
        tc1.setStatus(TestStatus.PASSED);
        //        System.out.println(tc1.getStatus());
        //  tc2.setStatus("DONE");
        tc2.setStatus(TestStatus.FAILED);
        tc3.setStatus(TestStatus.SKIPPED);
        TestCase[] tests = {tc1, tc2, tc3, tc4, tc5};
        ResultPrinter[] printers = {new DetailedPrinter(), new ShortPrinter()};
        for (ResultPrinter printer : printers) {
            System.out.println("---" + printer.getClass().getSimpleName() + "---");
            for (TestCase test : tests) {
                int duration = 100 + random.nextInt(401);
                System.out.println(printer.format(test) + " - " + duration + "ms");

            }

//          System.out.println(tc2.getStatus());
//          System.out.println(TestCase.getCount());
//        System.out.println(tc1.describe());
//        System.out.println(tc2.describe());
//        System.out.println(tc3.describe());
//        System.out.println("Total: " + TestCase.getCount());
        }
        int passed = 0, failed = 0, skipped = 0, notRun = 0;

        for (TestCase test : tests) {
            switch (test.getStatus()) {
                case PASSED -> passed++;
                case FAILED -> failed++;
                case SKIPPED -> skipped++;
                case NOT_RUN -> notRun++;
            }
        }

        System.out.println("Passed: " + passed + ", Failed: " + failed
                + ", Skipped: " + skipped + ", Not run: " + notRun);
        TestSuite suite = new TestSuite();
        suite.add(tc1);
        suite.add(tc2);
        suite.add(tc3);

        System.out.println("Size: " + suite.size());
        TestCase found = suite.findByTitle("Logout");
        System.out.println(found != null ? found.describe() : "Not found");

        TestCase missing = suite.findByTitle("Nonexistent");
        System.out.println(missing);

    }

    ;

}
