// Child class 3: ব্যক্তিগত Task
public class PersonalTask extends Task {
    private String note;

    public PersonalTask(String title, String note) {
        super(title);
        this.note = note;
    }

    @Override
    public String getType() { return "Personal"; }

    @Override
    public String getDetails() { return "Note: " + note; }
}
