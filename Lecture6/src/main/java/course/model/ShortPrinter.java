package course.model;

public class ShortPrinter extends ResultPrinter{
    @Override
    public String format(TestCase tc){
        return "Test" + tc.getId() + " " + tc.getStatus();
    }
}
