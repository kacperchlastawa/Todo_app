
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class TaskManager{
        private int nextId = 1;
        private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String description) {
      
        Task newTask = new Task(nextId++, description);
        tasks.add(newTask);
    }
    
    public void removeTask(int taskId) {
        int sizeBefore = tasks.size();
        tasks.removeIf(task -> task.getId() == taskId);
        int sizeAfter = tasks.size();
        String ifnotremoved = (sizeBefore == sizeAfter) ?
        "Task with ID " + taskId + " not removed. There was a problem" : "Task with ID " + taskId + " removed successfully.";
        System.out.println(ifnotremoved);
    }   
    public void listTasks() {
        if(tasks.isEmpty()){
            System.out.println("No tasks available.");
        }
        for(Task task : tasks){
            System.out.println(task);
        }
    }
    public void saveToFile(String filename) {
        try(FileWriter writer = new FileWriter(filename)){
            
            for(Task task : tasks){
                writer.write(task.getId() + ";" + task.getDescription() + "\n");
            }

        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
    public void loadFromFile(String filename) {
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(filename))){
            String line;
            tasks.clear();
            while((line = bufferedReader.readLine())!= null)
                {
                    String[] parts = line.split(";", 2);
                    if(parts.length == 2){
                        int id = Integer.parseInt(parts[0]);
                        String description = parts[1];
                        Task task = new Task(id, description);
                        tasks.add(task);
                        if(id >= nextId){
                            nextId = id + 1;
                        }
                    }
                }
        }
        catch (IOException e){
            e.printStackTrace();
        }
        
    }

    }

