public class Main {
    public static void main(String[] args) {
        Task task1 = new Task(1, "Buy groceries", "Pending");
        Task task2 = new Task(2, "Finish report", "Completed");

        System.out.println(task1);
        System.out.println(task2);
    }
}

class Task {
    int id;
    String title;
    String status;

    public Task(int id, String title, String status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }

    @Override
    public String toString() {
        return "Task ID: " + id + ", Title: " + title + ", Status: " + status;
    }
}
