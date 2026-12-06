package dto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * DTO chieu VE: ket qua can hien thi (Service -> Controller -> View).
 */
public class StudentResponseDTO {

    // Thong bao can hien thi (vi du tieu de), null neu khong co
    private String message;

    // Thong tin tung hoc sinh da xep loai
    private List<StudentInfoDTO> studentInfoList;

    // Phan tram theo loai, key "A", "B", "C", "D" (rong neu khong co thong ke)
    private HashMap<String, Double> percentMap;

    /**
     * Tao DTO rong voi danh sach va thong ke rong.
     */
    public StudentResponseDTO() {
        this.studentInfoList = new ArrayList<>();
        this.percentMap = new HashMap<>();
    }

    /**
     * Lay thong bao.
     *
     * @return thong bao, hoac null neu khong co
     */
    public String getMessage() {
        return message;
    }

    /**
     * Gan thong bao.
     *
     * @param newMessage thong bao moi
     */
    public void setMessage(String newMessage) {
        this.message = newMessage;
    }

    /**
     * Lay thong tin cac hoc sinh.
     *
     * @return danh sach thong tin hoc sinh
     */
    public List<StudentInfoDTO> getStudentInfoList() {
        return studentInfoList;
    }

    /**
     * Gan thong tin cac hoc sinh.
     *
     * @param newInfoList danh sach thong tin hoc sinh moi
     */
    public void setStudentInfoList(List<StudentInfoDTO> newInfoList) {
        this.studentInfoList = newInfoList;
    }

    /**
     * Lay thong ke phan tram theo loai.
     *
     * @return map phan tram, key la A, B, C, D
     */
    public HashMap<String, Double> getPercentMap() {
        return percentMap;
    }

    /**
     * Gan thong ke phan tram theo loai.
     *
     * @param newPercentMap map phan tram moi
     */
    public void setPercentMap(HashMap<String, Double> newPercentMap) {
        this.percentMap = newPercentMap;
    }
}
