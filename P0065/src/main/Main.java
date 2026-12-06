package main;

import constants.Message;
import controller.StudentController;
import dto.StudentRequestDTO;
import utils.InputHelper;

/**
 * Diem khoi dau J1.S.P0065: nhap du lieu (qua Utils), dong goi DTO roi chuyen cho Controller.
 */
public final class Main {

    // Ngan tao doi tuong vi lop chi chua ham static
    private Main() {
    }

    // Nhap hoc sinh den khi nguoi dung chon N, sau do hien thi ket qua va thoat
    public static void main(String[] args) {
        StudentController controller = new StudentController();
        boolean inputMore = true;

        controller.displayTitle();

        // Nhap thong tin hoc sinh den khi nguoi dung chon N
        do {
            controller.addStudent(inputStudent());
            inputMore = InputHelper.inputYesNo(Message.INPUT_CONTINUE);
        } while (inputMore);

        controller.displayResult();
    }

    // Nhap thong tin mot hoc sinh va dong goi thanh RequestDTO
    private static StudentRequestDTO inputStudent() {
        StudentRequestDTO request = new StudentRequestDTO();

        request.setName(InputHelper.inputString(Message.INPUT_NAME));
        request.setClasses(InputHelper.inputString(Message.INPUT_CLASSES));
        request.setMaths(inputMark(Message.SUBJECT_MATHS));
        request.setChemistry(inputMark(Message.SUBJECT_CHEMISTRY));
        request.setPhysics(inputMark(Message.SUBJECT_PHYSICS));

        return request;
    }

    // Nhap diem mot mon hoc, loi nhac co dang "Ten mon:"
    private static double inputMark(String subject) {
        return InputHelper.inputMark(String.format(Message.INPUT_MARK, subject), subject);
    }
}
