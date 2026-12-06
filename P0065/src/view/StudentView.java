package view;

import constants.Constants;
import constants.Message;
import constants.StudentType;
import dto.StudentInfoDTO;
import dto.StudentResponseDTO;
import java.util.HashMap;
import java.util.List;

/**
 * View: nhan ResponseDTO tu Controller qua thuoc tinh va in ra man hinh.
 */
public class StudentView {

    // Du lieu can hien thi (Controller gan vao)
    private StudentResponseDTO responseDTO;

    /**
     * Nhan ResponseDTO tu Controller.
     *
     * @param newResponseDTO ket qua can hien thi
     */
    public void setResponseDTO(StudentResponseDTO newResponseDTO) {
        this.responseDTO = newResponseDTO;
    }

    /**
     * In thong bao (neu co), thong tin tung hoc sinh va thong ke % (neu co).
     */
    public void display() {
        // Co thong bao (vi du tieu de) -> in ra
        if (responseDTO.getMessage() != null) {
            System.out.println(responseDTO.getMessage());
        }

        displayStudentInfo();
        displayStatistics();
    }

    /**
     * In thong tin tung hoc sinh da xep loai.
     */
    private void displayStudentInfo() {
        List<StudentInfoDTO> studentInfoList = responseDTO.getStudentInfoList();

        // In lan luot tung hoc sinh, danh so tu 1
        for (int i = 0; i < studentInfoList.size(); i++) {
            StudentInfoDTO info = studentInfoList.get(i);

            System.out.println(String.format(Message.STUDENT_HEADER, (i + 1)));
            System.out.println(String.format(Message.STUDENT_NAME, info.getName()));
            System.out.println(String.format(Message.STUDENT_CLASSES, info.getClasses()));
            System.out.println(String.format(Message.STUDENT_AVG, round(info.getAverage())));
            System.out.println(String.format(Message.STUDENT_TYPE, info.getType()));
        }
    }

    /**
     * In thong ke phan tram theo thu tu A, B, C, D.
     */
    private void displayStatistics() {
        HashMap<String, Double> percentMap = responseDTO.getPercentMap();

        // Khong co thong ke -> khong in gi
        if (percentMap.isEmpty()) {
            return;
        }

        System.out.println(Message.CLASSIFICATION_HEADER);

        // Duyet enum de luon in dung thu tu (HashMap khong giu thu tu)
        for (StudentType type : StudentType.values()) {
            String percent = round(percentMap.get(type.name()));

            System.out.println(String.format(Message.CLASSIFICATION_LINE, type.name(), percent));
        }
    }

    /**
     * Lam tron toi da 2 chu so thap phan de in (10 -> 10.0, 8.3333 -> 8.33).
     *
     * @param value gia tri can in
     * @return chuoi da lam tron
     */
    private String round(double value) {
        double rounded = (Math.round(value * Constants.ROUND_FACTOR)) / Constants.ROUND_FACTOR;

        return String.valueOf(rounded);
    }
}
