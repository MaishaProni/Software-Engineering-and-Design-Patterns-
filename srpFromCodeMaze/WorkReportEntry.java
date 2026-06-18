package srpFromCodeMaze;
public class WorkReportEntry {

    private String ProjectCode ;
    private String ProjectName;
    private int SpentHours;

    public WorkReportEntry(String projectCode, String projectName, int spentHours) {
        this.ProjectCode = projectCode;
        this.ProjectName = projectName;
        SpentHours = spentHours;
    }

    public String getProjectCode() {
        return ProjectCode;
    }

    public void setProjectCode(String projectCode) {
        this.ProjectCode = projectCode;
    }

    public String getProjectName() {
        return ProjectName;
    }
     public void setProjectName(String   projectName) {
        this.ProjectName = projectName; 
     }
    public int getSpentHours() {
        return SpentHours;}

        public void setSpentHours(int spentHours) {
        SpentHours = spentHours;    }
    
}
