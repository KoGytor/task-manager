package project;
public class Task {
    private String name;
    private int id;
    private boolean done;
    static int ID = 0;

    Task(String name) {
        this.name = name;
        ID++;
        this.id = ID;
        this.done = false;
    }
    
    Task(String name, int id, boolean done) {
        this.name = name;
        this.id = id;
        this.done = done;
        if (id > ID) {
            ID = id;
        }
    }

    void markDone() {
        done = true;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public boolean getDone() {
        return done;
    }

    public String toLine() {
        return id + ";" + name + ";" + done;
    }

    @Override 
    public String toString() {
        return id + ". [" + (done ? "x" : " ") + "] " + name;
    }
}