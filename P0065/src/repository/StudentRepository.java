package repository;

import java.util.ArrayList;
import java.util.List;
import model.Student;

/**
 * Repository luu danh sach hoc sinh trong bo nho (chi them va lay, khong co nghiep vu).
 */
public class StudentRepository {

    // Kho du lieu: hoc sinh theo thu tu nhap
    private final List<Student> studentList;

    /**
     * Tao kho rong.
     */
    public StudentRepository() {
        this.studentList = new ArrayList<>();
    }

    /**
     * Luu mot hoc sinh vao cuoi kho.
     *
     * @param student hoc sinh can luu
     */
    public void save(Student student) {
        studentList.add(student);
    }

    /**
     * Lay toan bo hoc sinh.
     *
     * @return ban sao danh sach (them/xoa tren ban sao khong anh huong kho)
     */
    public List<Student> findAll() {
        return new ArrayList<>(studentList);
    }
}
