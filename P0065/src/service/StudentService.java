package service;

import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import model.Student;
import repository.StudentRepository;

/**
 * Service (tang nghiep vu) dieu phoi cac chuc nang hoc sinh - phan "Model"
 * trong so do MVC cung voi MarkCalculation, Repository va Entity.
 * Trach nhiem duy nhat (SRP): noi Repository voi MarkCalculation va chuyen doi
 * DTO <-> Model. Phan tinh toan giao cho MarkCalculation.
 * Khong doc ban phim, khong in ra man hinh.
 */
public class StudentService {

    // Repository dung de luu va lay hoc sinh
    private final StudentRepository studentRepository;
    // Doi tuong tinh toan diem, xep loai, thong ke
    private final MarkCalculation markCalculation;

    /**
     * Khoi tao Service cung Repository va MarkCalculation cua no.
     */
    public StudentService() {
        studentRepository = new StudentRepository();
        markCalculation = new MarkCalculation();
    }

    /**
     * Them hoc sinh: chuyen RequestDTO thanh Student roi luu vao Repository.
     *
     * @param request du lieu hoc sinh nguoi dung nhap
     */
    public void addStudent(StudentRequestDTO request) {
        Student student = markCalculation.createStudent(request.getName(), request.getClasses(),
                request.getMaths(), request.getChemistry(), request.getPhysics());
        studentRepository.save(student);
    }

    /**
     * Lay danh sach hoc sinh da xep loai, chuyen sang ResponseDTO de hien thi.
     *
     * @return danh sach ResponseDTO theo thu tu nhap
     */
    public List<StudentResponseDTO> getClassifiedStudents() {
        List<StudentResponseDTO> responseList = new ArrayList<>();
        List<Student> classified = markCalculation.averageStudent(studentRepository.findAll());
        // Chuyen tung hoc sinh da xep loai sang ResponseDTO
        for (Student student : classified) {
            responseList.add(toResponse(student));
        }
        return responseList;
    }

    /**
     * Lay thong ke phan tram hoc sinh theo tung loai.
     *
     * @return HashMap voi key "A", "B", "C", "D" va value la phan tram
     */
    public HashMap<String, Double> getStatistics() {
        List<Student> classified = markCalculation.averageStudent(studentRepository.findAll());
        return markCalculation.getPercentTypeStudent(classified);
    }

    /**
     * Chuyen Student (da xep loai) thanh ResponseDTO.
     *
     * @param student hoc sinh da co average va type
     * @return du lieu san sang hien thi
     */
    private StudentResponseDTO toResponse(Student student) {
        return new StudentResponseDTO(student.getName(), student.getClasses(),
                student.getAverage(), student.getType().name());
    }
}
