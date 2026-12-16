/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dto.TaskRequestDTO;
import repository.TaskRepository;
import view.TaskView;
import constants.TaskType;
import dto.TaskResponseDTO;
import java.util.ArrayList;
import java.util.List;
import model.Task;

/**
 *
 * @author pc
 */
public class TaskController {

    private TaskRepository taskRepository;
    private TaskView taskView;

    public TaskController() {
        taskView = new TaskView();
        taskRepository = new TaskRepository();

    }

    //them task
    public void addTask(TaskRequestDTO dto) {
        taskRepository.addTask(dto);
    }
    //xoa task

    public void deleteTask(int taskId) throws Exception {
        taskRepository.deleteTask(taskId);
    }
    //hien thi danh sach task

    public void displayTask() {
        List<TaskResponseDTO> taskResponseList = new ArrayList<>();

//chuyen tung task sang responseDTO      
        for (Task t : taskRepository.getTasks()) {
            taskResponseList.add(convertToResponseDTO(t));

        }
        taskView.setData(taskResponseList);
        taskView.display();
    }
    //ham chuyen doi 2 truong hop taskType thanh taskResponseDTO

    private TaskResponseDTO convertToResponseDTO(Task t) {

        

        //StringBuilder strb = new StringBuilder();
        String time = String.valueOf(t.getTo() - t.getFrom());

        return new TaskResponseDTO(
                t.getId(),
                t.getRequirementName(),
                t.getTaskType(),
                t.getDate(),
                time,
                t.getAssignee(),
                t.getReviewer()
        );
    }
}
