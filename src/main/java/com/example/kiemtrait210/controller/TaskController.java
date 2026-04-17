package com.example.kiemtrait210.controller;

import com.example.kiemtrait210.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    List<TaskItem> taskList = new ArrayList<>(
            Arrays.asList(
                    new TaskItem("1", "code", LocalDate.of(2026, 5, 1), "HIGH")
            )
    );
    @GetMapping
    public String getTasks(Model model) {
        model.addAttribute("tasks", taskList);
        return "task-list";
    }

    @GetMapping("/new")
    public String showTaskForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }
    @PostMapping
    public String addTask(TaskItem taskItem, Model model) {
        if (isValid(taskItem)) {
            taskList.add(taskItem);
            return "redirect:/tasks";
        } else {
            model.addAttribute("taskItem", taskItem);
            model.addAttribute("error", "Thông tin không hợp lệ.");
            return "task-form";
        }
    }

    private boolean isValid(TaskItem taskItem) {
        return taskItem.getId() != null && taskItem.getId().length() >= 5 &&
                taskItem.getTitle() != null && taskItem.getTitle().length() >= 5 &&
                taskItem.getDeadline() != null && taskItem.getDeadline().isAfter(LocalDate.now()) &&
                (taskItem.getPriority().equals("HIGH") || taskItem.getPriority().equals("MEDIUM") || taskItem.getPriority().equals("LOW"));
    }

}
