// Parent class (abstract) - সব ধরনের Task এর common অংশ এখানে
public abstract class Task {
    private String title;
    private boolean done;

    public Task(String title) {
        this.title = title;
        this.done = false;
    }

    public String getTitle() { return title; }
    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }

    // Polymorphism: প্রতিটি child class নিজের মতো করে এই method দুটো লিখবে
    public abstract String getType();
    public abstract String getDetails();

    @Override
    public String toString() {
        String mark = done ? "[x] " : "[ ] ";
        return mark + "(" + getType() + ") " + title + " - " + getDetails();
    }
}
