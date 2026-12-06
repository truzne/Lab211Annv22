package service;

import dto.StudentInfoDTO;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import java.util.ArrayList;
import java.util.List;
import model.Student;
import repository.StudentRepository;

/**
 * Service dieu phoi: noi Repository voi MarkCalculation va doi qua lai giua DTO va Model.
 */
public class StudentService {

    private final StudentRepository studentRepository;
    private final MarkCalculation markCalculation;

    // Tao Service cung Repository va MarkCalculation
    public StudentService() {
        this.studentRepository = new StudentRepository();
        this.markCalculation = new MarkCalculation();
    }

    // Them hoc sinh: doi RequestDTO thanh Student roi luu
    public void addStudent(StudentRequestDTO request) {
        Student student = markCalculation.createStudent(request.getName(),
                request.getClasses(), request.getMaths(), request.getChemistry(),
                request.getPhysics());

        studentRepository.save(student);
    }

    // Xep loai tat ca hoc sinh va thong ke % theo loai
    public StudentResponseDTO getClassifiedResult() {
        StudentResponseDTO response = new StudentResponseDTO();
        List<StudentInfoDTO> studentInfoList = new ArrayList<>();
        List<Student> studentList = markCalculation.averageStudent(studentRepository.findAll());

        // Doi tung hoc sinh da xep loai sang StudentInfoDTO
        for (Student student : studentList) {
            studentInfoList.add(convertToInfo(student));
        }

        response.setStudentInfoList(studentInfoList);
        response.setPercentMap(markCalculation.getPercentTypeStudent(studentList));
        return response;
    }

    // Doi Student (da xep loai) thanh StudentInfoDTO
    private StudentInfoDTO convertToInfo(Student student) {
        return new StudentInfoDTO(student.getName(), student.getClasses(),
                student.getAverage(), student.getType().name());
    }
}
