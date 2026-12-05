package Homework;

import java.util.Random;

public class TestCaseMain {
    public static void main(String[] args) {
        Random random = new Random();
        TestCase tc1 = new TestCase(1, "Login with valid credentials");
        TestCase tc2 = new TestCase(2, "Login with wrong password");
        TestCase tc3 = new TestCase(3, "Logout");
//          System.out.println(tc1.getId());
//          System.out.println(tc1.getTitle());
//          System.out.println(tc1.getStatus());
        tc1.setStatus("PASSED");
//          System.out.println(tc1.getStatus());
//          tc2.setStatus("DONE");
        tc2.setStatus("FAILED");
TestCase[] tests = {tc1,tc2,tc3};
for (TestCase test : tests){
    int duration = 100 + random.nextInt(401);
    System.out.println(test.describe() + " - " + duration + "ms");
}
//          System.out.println(tc2.getStatus());
//          System.out.println(TestCase.getCount());
//        System.out.println(tc1.describe());
//        System.out.println(tc2.describe());
//        System.out.println(tc3.describe());
//        System.out.println("Total: " + TestCase.getCount());
    }
}
