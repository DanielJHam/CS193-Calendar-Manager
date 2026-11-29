import java.time.OffsetDateTime;
public class Assignment {
    private String name;
    private OffsetDateTime dueDate;

    public Assignment(String name, String dueDate){
        this.name = name;
        this.dueDate = OffsetDateTime.parse(dueDate);
        if(name.contains("Due")) {
            this.name = name.substring(0, name.length() - 3);
        }
    }

    public Assignment(String name, OffsetDateTime dueDate) {
        this.name = name;
        this.dueDate = dueDate;
        if(name.contains("Due")) {
            this.name = name.substring(0, name.length() - 3);
        }
    }

    public Assignment(String name) {
        this.name = name;
        dueDate = null;
    }
    public String getName(){
        return name;
    }

    public OffsetDateTime getDueDate(){
        return dueDate;
    }

    @Override
    public boolean equals(Object o) {
        if(o instanceof Assignment a){
            return a.name.equals(name) && a.dueDate.equals(dueDate);
        }
        return false;
    }

    @Override
    public String toString() {
        String output = "Assignment: " + name + " Due: " + dueDate.toString();
        return output;
    }

}
