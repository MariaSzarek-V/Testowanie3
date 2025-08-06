package coderslab;

public class Task {
    private int id;
    private String title;
    private String description;
    private String status;
    private static int counter = 0;

    public Task(String title, String description, String status) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.id = ++counter;
    }

    public String getStatus() {
        return this.status;
    }

    public void changeStatus(String newStatus){
        this.status = newStatus;

    }

    public void completeTask(){
        this.status = "completed";
    }


}
