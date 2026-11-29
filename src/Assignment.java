import java.time.OffsetDateTime;
import java.time.ZoneId;

public class Assignment {
    private String name;
    private OffsetDateTime dueDate;
    private String id;
    public Assignment(String name, String dueDate){
        this.name = name;
        this.dueDate = OffsetDateTime.parse(dueDate);
        //This line for both constructors is for Brightspace, as they had the word Due in the title
        if(name.contains("Due")) {
            this.name = name.substring(0, name.length() - 3);
        }
        createID();
    }

    public Assignment(String name, OffsetDateTime dueDate) {
        this.name = name;
        this.dueDate = dueDate;
        if(name.contains("Due")) {
            this.name = name.substring(0, name.length() - 3);
        }
        createID();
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

    public String getID() {
        return id;
    }

    //this is for importing as this will cause it to update instead of Adding a duplicate
    private void createID() {
        id = name.replace(' ', '-').replace(',','.') + dueDate.toString();
        id = id.toLowerCase();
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
        String output = "Assignment: " + name + " Due: " + dueDate.atZoneSameInstant(ZoneId.systemDefault()).toString();
        return output;
    }

}
