package service;

import constants.Constants;
import constants.StudentType;
import java.util.HashMap;
import java.util.List;
import model.Student;

/**
 * Tinh toan diem: tao hoc sinh, tinh diem trung binh, xep loai va thong ke %.
 * Chua 3 ham bat buoc cua de P0065 (createStudent, averageStudent, getPercentTypeStudent).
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
     * @return hoc sinh chua xep loai
     */
    public Student createStudent(String name, String classes, double maths,
            double chemistry, double physics) {
        return new Student(name, classes, maths, chemistry, physics);
    }

    /**
     * Chuc nang 2: tinh diem trung binh va xep loai, gan ket qua len tung Student.
     *
     * @param studentList danh sach hoc sinh chua xep loai
     * @return danh sach hoc sinh da xep loai
     */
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

    /**
     * Chuc nang 3: thong ke phan tram hoc sinh theo tung loai.
     *
     * @param studentList danh sach hoc sinh da xep loai
     * @return map phan tram voi key "A", "B", "C", "D"
     */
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

    /**
     * Xep loai theo diem trung binh. Dung EPSILON de bu sai so so thuc.
     *
     * @param average diem trung binh
     * @return loai A (>7.5), B (6 den 7.5), C (4 den duoi 6) hoac D (duoi 4)
     */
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
}
