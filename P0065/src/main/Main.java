package main;

import constants.Message;
import controller.StudentController;
import dto.StudentRequestDTO;
import utils.InputHelper;

/**
 * Diem khoi dau chuong trinh J1.S.P0065 - mui ten "Request" tu User toi Controller.
 * Trach nhiem duy nhat (SRP): thu thap du lieu nguoi dung (qua InputHelper),
 * dong goi thanh RequestDTO roi chuyen cho Controller.
 * Khong xu ly nghiep vu, khong goi Service/Repository, khong in ket qua.
 */
public class Main {

    /**
     * Ham main: nhap hoc sinh den khi nguoi dung chon N, sau do hien thi ket qua va thoat.
     *
     * @param args tham so dong lenh (khong dung)
     */
    public static void main(String[] args) {
        StudentController controller = new StudentController();
        controller.displayTitle();

        // Chuc nang 1: nhap thong tin hoc sinh, lap lai den khi nguoi dung chon N
        boolean inputMore;
        do {
            controller.addStudent(inputStudent());
            inputMore = InputHelper.inputYesNo(Message.INPUT_CONTINUE);
        } while (inputMore);

        // Chuc nang 2: xep loai, thong ke % va hien thi ket qua
        controller.displayResult();
    }

    /**
     * Thu thap thong tin mot hoc sinh va dong goi thanh RequestDTO.
     *
     * @return RequestDTO chua du lieu da hop le dinh dang
     */
    private static StudentRequestDTO inputStudent() {
        String name = InputHelper.inputString(Message.INPUT_NAME);
        String classes = InputHelper.inputString(Message.INPUT_CLASSES);
        double maths = inputMark(Message.SUBJECT_MATHS);
        double chemistry = inputMark(Message.SUBJECT_CHEMISTRY);
        double physics = inputMark(Message.SUBJECT_PHYSICS);
        return new StudentRequestDTO(name, classes, maths, chemistry, physics);
    }

    /**
     * Nhap diem cua mot mon hoc, loi nhac co dang "Ten mon:".
     *
     * @param subject ten mon hoc
     * @return diem hop le
     */
    private static double inputMark(String subject) {
        return InputHelper.inputMark(String.format(Message.INPUT_MARK, subject), subject);
    }
}
