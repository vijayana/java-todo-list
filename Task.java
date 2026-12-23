public class Task {
    String name;
    boolean isDone;

    public Task(String name) {
        this.name = name;
        this.isDone = false;
    }

    public Task(String name, boolean isDone) {
        this.name = name;
        this.isDone = isDone;
    }

    public String toString() {
        if (isDone) {
            return name + " - DONE ✅";
        } else {
            return name + " - PENDING ⏳";
        }
    }
}
