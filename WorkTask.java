// Child class 2: কাজের Task (deadline সহ)
public class WorkTask extends Task {
    private String deadline;

    public WorkTask(String title, String deadline) {
        super(title);
        this.deadline = deadline;
    }

    @Override
    public String getType() { return "Work"; }

    @Override
    public String getDetails() { return "Deadline: " + deadline; }
}
