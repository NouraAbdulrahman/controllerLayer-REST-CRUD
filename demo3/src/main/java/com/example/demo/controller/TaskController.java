package com.example.demo.controller;

import com.example.demo.task.Task;
import org.springframework.web.bind.annotation.*;
import org.yaml.snakeyaml.events.Event;

import java.util.ArrayList;

@RestController
@RequestMapping("api/vi/task")
public class TaskController {
        ArrayList<Task> tasks = new ArrayList<>();

        @GetMapping("/get")
        public ArrayList<Task> getTasks() {
            return tasks;
        }
    @PostMapping("/add")
    public String addTask(@RequestBody Task task) {
        tasks.add(task);
        return "Task added successfully";
    }
        @PutMapping("/update/{ID}")
        public String updateTask(@PathVariable String ID, @RequestBody Task task) {

            for (Task t : tasks) {
                if (t.getID().equals(ID)) {
                    t.setTitle(task.getTitle());
                    t.setDescription(task.getDescription());
                    t.setStatus(task.isStatus());
                    return "Task updated successfully";
                }
            }

            return "Task not found";
        }
    @DeleteMapping("/delete/{ID}")
    public String deleteTask(@PathVariable String ID) {

        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getID().equals(ID)) {
                tasks.remove(i);
                return "Task deleted successfully";
            }
        }

        return "Task not found";
    }


    @PutMapping("/status/{ID}")
    public String changeStatus(@PathVariable String ID) {

        for (Task t : tasks) {

            if (t.getID().equals(ID) ) {

                if (t.isStatus()) {
                    t.setStatus(false);
                } else {
                    t.setStatus(true);
                }

                return "Task status updated successfully";
            }
        }

        return "Task not found";
    }

    @GetMapping("/search/{title}")
    public ArrayList<Task> searchTask(@PathVariable String title) {

        ArrayList<Task> result = new ArrayList<>();

        for (Task t : tasks) {
            if (t.getTitle().equalsIgnoreCase(title)) {
                result.add(t);
            }
        }

        return result;
    }

    }
