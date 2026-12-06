package repository;

import java.util.ArrayList;
import java.util.List;
import model.Student;

/**
 * Repository (tang truy xuat du lieu) luu danh sach hoc sinh trong bo nho.
 * Trach nhiem duy nhat (SRP): luu va lay du lieu Student.
 * Chi lam viec voi Model, khong nhan DTO, khong in ra man hinh.
 */
public class StudentRepository {

    // Kho du lieu: danh sach hoc sinh theo thu tu nhap
    private final List<Student> studentList;

    /**
     * Khoi tao kho rong.
     */
    public StudentRepository() {
        studentList = new ArrayList<>();
    }

    /**
     * Luu mot hoc sinh vao cuoi danh sach.
     *
     * @param student hoc sinh can luu
     */
    public void save(Student student) {
        studentList.add(student);
    }

    /**
     * Lay toan bo hoc sinh.
     *
     * @return ban sao danh sach (them/xoa tren ban sao khong anh huong kho goc)
     */
    public List<Student> findAll() {
        return new ArrayList<>(studentList);
    }
}
