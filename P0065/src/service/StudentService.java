package service;

import constants.Constants;
import constants.Message;
import constants.StudentType;
import dto.StudentInfoDTO;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import model.Student;
import repository.StudentRepository;

/**
 * Service chi chua nghiep vu hoc sinh: luu, tinh diem trung binh, xep loai va thong ke %.
 * Chua 2 ham bat buoc cua de P0065 (averageStudent, getPercentTypeStudent);
 * tao Student nam o StudentRepository.save.
 */
public class StudentService {

    private final StudentRepository studentRepository;

    // Tao Service cung Repository cua no
    public StudentService() {
        this.studentRepository = new StudentRepository();
    }

    // // Them hoc sinh: doi RequestDTO thanh Student roi luu
    // public void addStudent(StudentRequestDTO request) {
    //     Student student = createStudent(request.getName(), request.getClasses(),
    //             request.getMaths(), request.getChemistry(), request.getPhysics());

    //     studentRepository.save(student);
    // }

    // Them hoc sinh: chuyen RequestDTO xuong Repository de tao Student va luu
    public void addStudent(StudentRequestDTO request) {
        studentRepository.save(request);
    }

    // Xep loai tat ca hoc sinh va thong ke % theo loai
    public StudentResponseDTO getClassifiedResult() {
        StudentResponseDTO response = new StudentResponseDTO();
        List<StudentInfoDTO> studentInfoList = new ArrayList<>();
        List<Student> studentList = averageStudent(studentRepository.findAll());
        

        // Chua co hoc sinh -> chi tra ve thong bao danh sach rong
        if (studentList.isEmpty()) {
            response.setMessage(Message.EMPTY_LIST);
            return response;
        }
        // Doi tung hoc sinh da xep loai sang StudentInfoDTO
        for (Student student : studentList) {
            studentInfoList.add(convertToInfo(student));
        }

        response.setStudentInfoList(studentInfoList);
        response.setPercentMap(getPercentTypeStudent(studentList));
        return response;
    }

    // // Chuc nang 1: tao doi tuong Student tu du lieu da nhap
    // public Student createStudent(String name, String classes, double maths,
    //         double chemistry, double physics) {
    //     return new Student(name, classes, maths, chemistry, physics);
    // }

    // Chuc nang 2: tinh diem trung binh va xep loai, gan ket qua len tung Student
    public List<Student> averageStudent(List<Student> studentList) {
        // Tinh diem trung binh va loai cho tung hoc sinh
        for (Student student : studentList) {
            double average = (student.getMaths() + student.getChemistry() + student.getPhysics())
                    / Constants.SUBJECT_COUNT;

            student.setAverage(average);
            student.setType(classify(average));
        }

        return studentList;
    }

    // Chuc nang 3: thong ke phan tram hoc sinh theo tung loai
    public HashMap<String, Double> getPercentTypeStudent(List<Student> studentList) {
        HashMap<String, Double> percentMap = new HashMap<>();

        // Dat moi loai = 0% de loai khong co hoc sinh van hien 0%
        for (StudentType type : StudentType.values()) {
            percentMap.put(type.name(), 0.0);
        }

        // Danh sach rong -> giu 0%, tranh chia cho 0
        if (studentList.isEmpty()) {
            return percentMap;
        }

        // Dem so hoc sinh cua tung loai
        for (Student student : studentList) {
            String key = student.getType().name();

            percentMap.put(key, percentMap.get(key) + 1);
        }

        // Doi so luong sang phan tram tren tong so hoc sinh
        for (StudentType type : StudentType.values()) {
            String key = type.name();

            percentMap.put(key, (percentMap.get(key) * Constants.PERCENT) / studentList.size());
        }

        return percentMap;
    }

    // Xep loai theo diem trung binh. Dung EPSILON de bu sai so so thuc
    private StudentType classify(double average) {
        // Lon hon 7.5 -> loai A
        if (average > (Constants.TYPE_A_MIN + Constants.EPSILON)) {
            return StudentType.A;
        }

        // Tu 6 den 7.5 -> loai B
        if (average >= (Constants.TYPE_B_MIN - Constants.EPSILON)) {
            return StudentType.B;
        }

        // Tu 4 den duoi 6 -> loai C
        if (average >= (Constants.TYPE_C_MIN - Constants.EPSILON)) {
            return StudentType.C;
        }

        // Con lai (duoi 4) -> loai D
        return StudentType.D;
    }

    // Doi Student (da xep loai) thanh StudentInfoDTO
    private StudentInfoDTO convertToInfo(Student student) {
        return new StudentInfoDTO(student.getName(), student.getClasses(),
                student.getAverage(), student.getType().name());
    }
}
