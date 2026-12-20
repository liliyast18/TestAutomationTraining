package course.model;

public class TestCase {
    private static int count = 0;
    private int id;
    private String title;
    private TestStatus status;

    public TestCase(int id, String title) {
        this.id = id;
        this.title = title;
        this.status = TestStatus.NOT_RUN;
        count++;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public TestStatus getStatus() {
        return status;
    }
    public void setStatus(TestStatus status){
       // if (status.equals("PASSED") || status.equals("FAILED") || status.equals("SKIPPED")) {
            this.status = status;
    //    }else {
      //      System.out.println("Error: invalid status ' " + status + " ' Allowed: PASSED, FAILED, SKIPPED");
        }

    public static int getCount(){
        return count;
    }
    public String describe(){
        return "#" + id + " " + title + " [" + status + "]";
    }
}
