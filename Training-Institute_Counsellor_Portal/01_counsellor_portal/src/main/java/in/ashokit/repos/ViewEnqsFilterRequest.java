package in.ashokit.repos;


public class ViewEnqsFilterRequest {
    private String classMode;
    private String courseName;
    private String enqStatus;

    // constructors (optional)
    public ViewEnqsFilterRequest() {}

    // getters & setters
    public String getClassMode() {
        return classMode;
    }

    public void setClassMode(String classMode) {
        this.classMode = classMode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getEnqStatus() {
        return enqStatus;
    }

    public void setEnqStatus(String enqStatus) {
        this.enqStatus = enqStatus;
    }
}
