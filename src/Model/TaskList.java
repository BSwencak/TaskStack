package Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

public class TaskList implements Serializable {
    private static final long serialVersionUID = 1L;
    private Task task;
    public ArrayList<Task> taskList = new ArrayList<>();
    private HashMap<String, Category> categories = new HashMap<>();

    public ArrayList<Task> getTaskList() {
        return taskList;
    }

    public void setTaskList(ArrayList<Task> taskList) {
        this.taskList = taskList;
    }

    public HashMap<String, Category> getCategories() {
        return categories;
    }

    public void setCategories(HashMap<String, Category> categories) {
        this.categories = categories;
    }


    public TaskList(){
        if (taskList.size()==0){
            createTaskList();
        }
    }

    public void createTaskList(){
        for (int i=1; i<=5; i++){
            task = new Task("Practice Problems "+i, " Subtitle", "Description", "11/02/2026", "High"," Math","Notes",false);
            taskList.add(task);
        }
        for (int i=1; i<=5; i++){
            task = new Task("Lab Work "+i, " Subtitle", "Desc", "11/05/2026", "Medium","Science","Notes",false);
            taskList.add(task);
        }
    }
    public void printTaskList(){
        for (Task taskList : taskList){
            System.out.println(taskList);
        }
    }

}
