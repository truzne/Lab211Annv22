/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package constants;

/**
 *
 * @author pc
 */
public final class Message {

    private Message() {

    }

    //hien thi MENU
    public static final String MENU
            = "\n================ TASK MANAGEMENT ===============\n"
            + "1. Add Task\n"
            + "2. Delete task\n"
            + "3. Display task\n"
            + "4. Exit\n";

//Hien thi nhap lieu
    public static final String INPUT_CHOICE = "Enter your choice: ";
    public static final String INPUT__REQUIREMENT = "Requirement Name: ";
    public static final String INPUT_TASK_TYPE = "Task Type: ";
    public static final String INPUT_DATE = "Date: ";
    public static final String INPUT_FROM = "From: ";
    public static final String INPUT_TO = "To: ";
    public static final String INPUT_ASSIGNEE = "Assignee: ";
    public static final String INPUT_REVIEWER = "Reviewer: ";
    public static final String INPUT_ID = "Enter ID: ";

//Hien thi bao loi
    public static final String EMPTY_INPUT = "input cannot be empty ";
    public static final String INVALID_NUMBER = "invalid number ";
    public static final String INVALID_RANGE = "Value is out of range ";
    public static final String INVALID_DATE = "Date formate must be dd-MM-yyyy ";
    public static final String INVALID_TASK_TYPE = "Task type must be from 1 to 4 ";
    public static final String INVALID_MENU = "Choice must be must be from 1 to 4 ";
    public static final String TASK_NOT_EXIST = "Task does not exist ";
    public static final String INVALID_PLAN_TIME = "time must be from 8.0 to 17.5 ";
    public static final String INVALID_FROM = "From value must be from 8.0 to 17.5 ";
    public static final String INVALID_TO = "To value must be from 8.0 to 17.5 ";
    public static final String INVALID_TIME = "From value must be less than to value ";
    public static final String INVALID_STEP_TIME = "Step time must be 0.5 ";

}
