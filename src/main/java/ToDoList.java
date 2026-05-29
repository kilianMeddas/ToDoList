import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONObject; //To use JSON
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

import static javafx.application.Platform.exit;


public class ToDoList extends Application {
    private Task editingTask = null;
    @Override
    public void start(Stage stage) {
        try {
            stage.setTitle("To do list");
            VBox vbox = new VBox();
            Label label = new Label("To do");

            vbox.getChildren().add(label);
            vbox.setAlignment(Pos.TOP_CENTER);
            vbox.setSpacing(10);
            vbox.setPadding(new Insets(10));

            TextField taskInput = new TextField();
            taskInput.setPromptText("Enter a task");

            vbox.getChildren().add(taskInput);

            HBox hbox = new HBox(10);
            hbox.setAlignment(Pos.CENTER);

            Button addButton = new Button("Add");
            Button deleteButton = new Button("Delete");
            Button editButton = new Button("Edit");
            Button exitButton = new Button("Exit");

            hbox.getChildren().addAll(addButton, deleteButton, editButton, exitButton);


            vbox.getChildren().add(hbox);

            ObservableList<Task> tasks = FXCollections.observableArrayList();

            ListView<Task> taskList = new ListView<>(tasks);
            vbox.getChildren().add(taskList);

            tasks.addAll(loadTasksFromJson());

            taskInput.setOnAction(e -> {
                if (taskInput.getText().isBlank()) return;

                try {
                    if (editingTask != null) {
                        EditInJson(taskInput.getText(), editingTask.getId(), tasks);
                        editingTask = null;
                        addButton.setText("Add");
                    } else {
                        AddInJSON(taskInput.getText(), tasks);
                    }

                    taskInput.clear();
                    taskInput.setPromptText("Enter a task");

                } catch (IOException | ParseException ex) {
                    throw new RuntimeException(ex);
                }
            });
            taskList.setOnMouseClicked(e -> {
                if (e.getClickCount() == 2) { // double click
                    Task selected = taskList.getSelectionModel().getSelectedItem();
                    try{

                        DeleteInJSON(selected.getId());
                        tasks.remove(selected);
                    } catch (IOException | ParseException ex) {
                        throw new RuntimeException(ex);
                    } catch (Exception ex){
                        ex.printStackTrace();
                    }
                }
            });
            addButton.setOnAction(e -> {
                if (!taskInput.getText().isBlank()) {

                    if (editingTask != null) {
                        // EDIT mode
                        try {
                            EditInJson(taskInput.getText(), editingTask.getId(), tasks);

                        } catch (IOException | ParseException ex) {
                            throw new RuntimeException(ex);
                        }
                        editingTask = null;
                        addButton.setText("Add");
                    } else {
                        // ADD mode
                        try {
                            AddInJSON(taskInput.getText(), tasks);
                        } catch (IOException | ParseException ex) {
                            throw new RuntimeException(ex);
                        }
                    }

                    taskInput.clear();
                    taskInput.setPromptText("Enter a task");
                }
            });
            deleteButton.setOnAction(e-> {
                Task selected = taskList.getSelectionModel().getSelectedItem();
                if (selected != null){
                    try{
                        DeleteInJSON(selected.getId());
                        tasks.remove(selected);

                    } catch (IOException | ParseException ex) {
                        throw new RuntimeException(ex);
                    } catch (Exception ex){
                        ex.printStackTrace();
                    }
                }
            });


            editButton.setOnAction(e -> {
                Task selected = taskList.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    taskInput.setText(selected.getName());
                    editingTask = selected;
                    addButton.setText("Update");
                }
            });

            exitButton.setOnAction(e->{
                exit();
            });


            // create a scene
            Scene scene = new Scene(vbox, 300, 500);

            // set the scene
            stage.setScene(scene);

            stage.show();
        } catch (Exception e){
            e.printStackTrace();
        }


    }



    private static void EditInJson(String newName, Long id, ObservableList<Task> tasks) throws IOException, ParseException {
        JSONArray jsonArray = loadJson();
        for (Object o : jsonArray) {
            if (((JSONObject) o).get("id").equals(id)) {
                ((JSONObject) o).put("Task", newName);
                break;
            }
        }

        for (int j = 0; j < tasks.size(); j++){
            if (tasks.get(j).getId() == id){
                tasks.set(j, new Task(id, newName));
                break;
            }
        }
        saveJson(jsonArray);


    }


    private static List<Task> loadTasksFromJson() throws IOException, ParseException {
        JSONArray jsonArray= loadJson();
        List<Task> list = new ArrayList<>();

        for (Object o : jsonArray) {
            Long id = (Long) ((JSONObject) o).get("id");
            String TaskName = (String) ((JSONObject) o).get("Task");
            list.add(new Task(id, TaskName));
        }
        return list;
    }


    static String filename = "ToDoList.json";

    public static JSONArray loadJson() throws IOException, ParseException {

        JSONParser jsonParser = new JSONParser();
        Object obj = jsonParser.parse(new FileReader(filename));
        return (JSONArray) obj;
    }

    public static void saveJson(JSONArray jsonArray) throws IOException {
        FileWriter file = new FileWriter(filename);
        file.write(jsonArray.toJSONString()); //What we want to write in it, it's write-in the RAM
        // file.flush(); // Say "Write now" (if close just after, it's not necessary)
        file.close(); // Write and close (do auto flush)
    }

    public static void AddInJSON(String TaskName, ObservableList<Task> tasks)
            throws IOException, ParseException {

        File f = new File(filename);
        JSONObject jsonFile = new JSONObject();
        jsonFile.put("Task", TaskName); // write in the JSONObject

        if (!f.exists() || f.length() == 0) {
            JSONArray jsonArray = new JSONArray();
            jsonFile.put("id", 0);
            jsonArray.add(jsonFile); // Add in a JSON array to have the final JSON format
            tasks.add(new Task(0, TaskName));

            saveJson(jsonArray);
        }
        else {
            JSONArray jsonArray = loadJson();
            if (jsonArray.isEmpty()){
                jsonFile.put("id", 0);
                tasks.add(new Task(0, TaskName));


            } else {
                Long max_index = 0L;
                for (Object o : jsonArray) {
                    JSONObject json = (JSONObject) o;
                    Long last_id = (Long) json.get("id");
                    if (last_id > max_index) {
                        max_index = last_id;
                    }
                }

                jsonFile.put("id", max_index+1);
                tasks.add(new Task(max_index+1, TaskName));


            }

            jsonArray.add(jsonFile); // Add in a JSON array to have the final JSON format
            saveJson(jsonArray);


        }
    }

    public static void DeleteInJSON(long TaskId) throws IOException, ParseException {
        JSONArray jsonArray = loadJson();

        for (int i = 0; i < jsonArray.size(); i++) {
            Long Id = (Long) ((JSONObject) jsonArray.get(i)).get("id");
            if (Id.equals(TaskId)){
                jsonArray.remove(i);
                break;
            }
        }
        saveJson(jsonArray);

    }

    public static void main(String[] args) {
        launch(args);
    }

}
