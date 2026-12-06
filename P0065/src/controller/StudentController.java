package controller;

import constants.Message;
import dto.StudentRequestDTO;
import service.StudentService;
import view.StudentView;

/**
 * Controller (tang dieu phoi) trong mo hinh MVC.
 * Trach nhiem duy nhat (SRP): nhan Request tu Main -> goi Service (Model)
 * lay ket qua -> gui du lieu sang View de hien thi.
 * Khong chua quy tac nghiep vu, khong doc ban phim, khong tu in ra man hinh.
 */
public class StudentController {

    // Tang Model: xu ly nghiep vu
    private final StudentService studentService;
    // Tang View: hien thi ket qua
    private final StudentView studentView;

    /**
     * Khoi tao Controller cung Service va View no dieu phoi.
     */
    public StudentController() {
        studentService = new StudentService();
        studentView = new StudentView();
    }

    /**
     * Hien thi tieu de chuong trinh.
     */
    public void displayTitle() {
        studentView.setMessage(Message.TITLE);
        studentView.displayMessage();
    }

    /**
     * Chuc nang 1: chuyen du lieu mot hoc sinh xuong Service de luu.
     *
     * @param request du lieu hoc sinh nguoi dung da nhap
     */
    public void addStudent(StudentRequestDTO request) {
        studentService.addStudent(request);
    }

    /**
     * Chuc nang 2: lay hoc sinh da xep loai va thong ke %, gui sang View hien thi.
     */
    public void displayResult() {
        studentView.setStudents(studentService.getClassifiedStudents());
        studentView.displayStudents();
        studentView.setStatistics(studentService.getStatistics());
        studentView.displayStatistics();
    }
}
