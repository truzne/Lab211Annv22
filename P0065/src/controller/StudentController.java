package controller;

import constants.Message;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import service.StudentService;
import view.StudentView;

/**
 * Controller: nhan DTO tu Main, goi Service, gui ket qua sang View (goi View 1 lan moi luong).
 */
public class StudentController {

    private final StudentService studentService;
    private final StudentView studentView;

    // Tao Controller cung Service va View
    public StudentController() {
        this.studentService = new StudentService();
        this.studentView = new StudentView();
    }

    // // Luong hien thi tieu de chuong trinh
    // public void displayTitle() {
    //     StudentResponseDTO response = new StudentResponseDTO();

    //     response.setMessage(Message.TITLE);
    //     studentView.setResponseDTO(response);
    //     studentView.display();
    // }

    // Luong hien thi menu (kem tieu de chuong trinh)
    public void displayMenu() {
        StudentResponseDTO response = new StudentResponseDTO();

        response.setMessage(Message.MENU);
        studentView.setResponseDTO(response);
        studentView.display();
    }

    // Luong nhap: chuyen du lieu mot hoc sinh xuong Service de luu
    public void addStudent(StudentRequestDTO request) {
        studentService.addStudent(request);
    }

    // Luong ket qua: xep loai, thong ke % va hien thi (View chi duoc goi 1 lan)
    public void displayResult() {
        studentView.setResponseDTO(studentService.getClassifiedResult());
        studentView.display();
    }
}
