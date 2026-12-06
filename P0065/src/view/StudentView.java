package view;

import constants.Constants;
import constants.Message;
import constants.StudentType;
import dto.StudentResponseDTO;
import java.util.HashMap;
import java.util.List;

/**
 * View (tang hien thi) - mui ten "Response" tra ket qua ve cho User.
 * Trach nhiem duy nhat (SRP): nhan du lieu Controller gui sang va in ra man hinh
 * (tieu de, tung hoc sinh, thong ke %). Chi lam tron so khi in.
 * Khong goi Service/Repository, khong xu ly nghiep vu, khong doc ban phim.
 */
public class StudentView {

    // Danh sach hoc sinh da xep loai can hien thi (Controller gan vao)
    private List<StudentResponseDTO> students;
    // Thong ke phan tram theo loai (Controller gan vao)
    private HashMap<String, Double> statistics;
    // Thong bao can hien thi, vi du tieu de (Controller gan vao)
    private String message;

    /**
     * Nhan danh sach hoc sinh tu Controller.
     *
     * @param students hoc sinh da xep loai
     */
    public void setStudents(List<StudentResponseDTO> students) {
        this.students = students;
    }

    /**
     * Nhan thong ke tu Controller.
     *
     * @param statistics phan tram theo loai, key "A", "B", "C", "D"
     */
    public void setStatistics(HashMap<String, Double> statistics) {
        this.statistics = statistics;
    }

    /**
     * Nhan thong bao tu Controller.
     *
     * @param message noi dung thong bao
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * In thong bao ra man hinh.
     */
    public void displayMessage() {
        System.out.println(message);
    }

    /**
     * In thong tin tung hoc sinh da xep loai.
     */
    public void displayStudents() {
        // In lan luot tung hoc sinh, danh so tu 1
        for (int i = 0; i < students.size(); i++) {
            StudentResponseDTO student = students.get(i);
            System.out.println(String.format(Message.STUDENT_HEADER, i + 1));
            System.out.println(String.format(Message.STUDENT_NAME, student.getName()));
            System.out.println(String.format(Message.STUDENT_CLASSES, student.getClasses()));
            System.out.println(String.format(Message.STUDENT_AVG, round(student.getAverage())));
            System.out.println(String.format(Message.STUDENT_TYPE, student.getType()));
        }
    }

    /**
     * In thong ke phan tram theo thu tu A, B, C, D (HashMap khong giu thu tu nen phai duyet enum).
     */
    public void displayStatistics() {
        System.out.println(Message.CLASSIFICATION_HEADER);
        // Duyet theo thu tu khai bao cua enum de luon in A, B, C, D
        for (StudentType type : StudentType.values()) {
            System.out.println(String.format(Message.CLASSIFICATION_LINE,
                    type.name(), round(statistics.get(type.name()))));
        }
    }

    /**
     * Lam tron toi da 2 chu so thap phan de in (10 -> 10.0, 8.3333 -> 8.33).
     *
     * @param value gia tri can in
     * @return chuoi da lam tron
     */
    private String round(double value) {
        return String.valueOf(Math.round(value * Constants.ROUND_FACTOR) / Constants.ROUND_FACTOR);
    }
}
