package repository;

import dto.StudentRequestDTO;
import java.util.ArrayList;
import java.util.List;
import model.Student;

/**
 * Repository luu danh sach hoc sinh trong bo nho (chi them va lay, khong co nghiep vu).
 */
public class StudentRepository {

    private final List<Student> studentList;

    // Tao kho rong
    public StudentRepository() {
        this.studentList = new ArrayList<>();
    }

    // // Luu mot hoc sinh vao cuoi kho
    // public void save(Student student) {
    //     studentList.add(student);
    // }

    // Tao Student tu du lieu da nhap (thay createStudent cu o Service) roi luu vao cuoi kho
    public void save(StudentRequestDTO request) {
        Student student = new Student(request.getName(), request.getClasses(),
                request.getMaths(), request.getChemistry(), request.getPhysics());

        studentList.add(student);
    }

    // Lay toan bo hoc sinh
    public List<Student> findAll() {
        return new ArrayList<>(studentList);
    }
}
