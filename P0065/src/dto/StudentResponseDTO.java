package dto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * DTO chieu VE: ket qua can hien thi (Service -> Controller -> View).
 */
public class StudentResponseDTO {

    private String message;
    private List<StudentInfoDTO> studentInfoList;
    private HashMap<String, Double> percentMap;

    // Tao DTO rong voi danh sach va thong ke rong
    public StudentResponseDTO() {
        this.studentInfoList = new ArrayList<>();
        this.percentMap = new HashMap<>();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String newMessage) {
        this.message = newMessage;
    }

    public List<StudentInfoDTO> getStudentInfoList() {
        return studentInfoList;
    }

    public void setStudentInfoList(List<StudentInfoDTO> newInfoList) {
        this.studentInfoList = newInfoList;
    }

    public HashMap<String, Double> getPercentMap() {
        return percentMap;
    }

    public void setPercentMap(HashMap<String, Double> newPercentMap) {
        this.percentMap = newPercentMap;
    }
}
