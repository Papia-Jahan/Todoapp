// Child class 1: পড়াশোনার Task
public class StudyTask extends Task {
    private String subject;

    public StudyTask(String title, String subject) {
        super(title);
        this.subject = subject;
    }

    @Override
    public String getType() { return "Study"; }

    @Override
    public String getDetails() { return "Subject: " + subject; }
}
