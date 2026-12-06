package service;

import constants.Constants;
import constants.StudentType;
import java.util.HashMap;
import java.util.List;
import model.Student;

/**
 * Lop tinh toan diem - chua 3 ham bat buoc cua de P0065
 * (createStudent, averageStudent, getPercentTypeStudent).
 * Trach nhiem duy nhat (SRP): tao hoc sinh, tinh diem trung binh, xep loai
 * va thong ke % theo loai. Khong luu tru, khong biet DTO, khong nhap/xuat.
 */
public class MarkCalculation {

    /**
     * Chuc nang 1: tao doi tuong Student tu du lieu da nhap.
     *
     * @param name      ten hoc sinh
     * @param classes   ten lop
     * @param maths     diem Toan
     * @param chemistry diem Hoa
     * @param physics   diem Ly
     * @return doi tuong Student chua xep loai
     */
    public Student createStudent(String name, String classes, double maths,
            double chemistry, double physics) {
        return new Student(name, classes, maths, chemistry, physics);
    }

    /**
     * Chuc nang 2: tinh diem trung binh va xep loai cho tung hoc sinh,
     * ket qua duoc gan truc tiep len doi tuong Student.
     *
     * @param students danh sach hoc sinh chua xep loai
     * @return danh sach hoc sinh da xep loai
     */
    public List<Student> averageStudent(List<Student> students) {
        // Tinh va gan diem trung binh + loai cho tung hoc sinh
        for (Student student : students) {
            double average = (student.getMaths() + student.getChemistry() + student.getPhysics())
                    / Constants.SUBJECT_COUNT;
            student.setAverage(average);
            student.setType(classify(average));
        }
        return students;
    }

    /**
     * Chuc nang 3: thong ke ty le phan tram hoc sinh theo tung loai.
     *
     * @param students danh sach hoc sinh da xep loai
     * @return HashMap voi key "A", "B", "C", "D" va value la phan tram
     */
    public HashMap<String, Double> getPercentTypeStudent(List<Student> students) {
        HashMap<String, Double> percentMap = new HashMap<>();
        // Khoi tao moi loai = 0 de loai khong co hoc sinh van hien 0%
        for (StudentType type : StudentType.values()) {
            percentMap.put(type.name(), 0.0);
        }
        // Danh sach rong thi giu nguyen 0%, tranh chia cho 0
        if (students.isEmpty()) {
            return percentMap;
        }
        // Dem so hoc sinh cua tung loai
        for (Student student : students) {
            String key = student.getType().name();
            percentMap.put(key, percentMap.get(key) + 1);
        }
        // Doi so luong thanh phan tram tren tong so hoc sinh
        for (StudentType type : StudentType.values()) {
            String key = type.name();
            percentMap.put(key, percentMap.get(key) * Constants.PERCENT / students.size());
        }
        return percentMap;
    }

    /**
     * Xep loai theo diem trung binh: A > 7.5; 6 <= B <= 7.5; 4 <= C < 6; D < 4.
     * Dung EPSILON de bu sai so so thuc (vd: 5.9 + 6.0 + 6.1 co the ra 17.999999...).
     *
     * @param average diem trung binh
     * @return loai tuong ung
     */
    private StudentType classify(double average) {
        // Lon hon 7.5 (that su) -> loai A
        if (average > Constants.TYPE_A_MIN + Constants.EPSILON) {
            return StudentType.A;
        }
        // Tu 6 tro len (den 7.5) -> loai B
        if (average >= Constants.TYPE_B_MIN - Constants.EPSILON) {
            return StudentType.B;
        }
        // Tu 4 tro len (duoi 6) -> loai C
        if (average >= Constants.TYPE_C_MIN - Constants.EPSILON) {
            return StudentType.C;
        }
        // Con lai (duoi 4) -> loai D
        return StudentType.D;
    }
}
