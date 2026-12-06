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

    // Lay thong bao
    public String getMessage() {
        return message;
    }

    // Gan thong bao
    public void setMessage(String newMessage) {
        this.message = newMessage;
    }

    // Lay thong tin cac hoc sinh
    public List<StudentInfoDTO> getStudentInfoList() {
        return studentInfoList;
    }

    // Gan thong tin cac hoc sinh
    public void setStudentInfoList(List<StudentInfoDTO> newInfoList) {
        this.studentInfoList = newInfoList;
    }

    // Lay thong ke phan tram theo loai
    public HashMap<String, Double> getPercentMap() {
        return percentMap;
    }

    // Gan thong ke phan tram theo loai
    public void setPercentMap(HashMap<String, Double> newPercentMap) {
        this.percentMap = newPercentMap;
    }
}
