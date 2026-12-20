package course.model;

public class DetailedPrinter extends ResultPrinter {
    @Override
    public String format(TestCase tc) {
        return "Test" + tc.getId() + " | Title:" + tc.getTitle() + " | Status:" + tc.getStatus();
    }
}
