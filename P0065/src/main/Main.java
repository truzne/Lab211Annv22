package main;

import constants.Constants;
import constants.Message;
import controller.StudentController;
import dto.StudentRequestDTO;
import java.util.Scanner;
import utils.Validation;

/**
 * Diem khoi dau J1.S.P0065: nhap du lieu bang Scanner va validate (qua Utils),
 * dong goi DTO roi chuyen cho Controller.
 */
public final class Main {

    private static final Scanner SCANNER = new Scanner(System.in);

    // Ham kiem tra mot chuoi nhap: tra ve gia tri hop le hoac nem Exception
    @FunctionalInterface
    private interface IChecker<T> {

        // Kiem tra va doi chuoi nhap sang gia tri kieu T
        T check(String input) throws Exception;
    }

    // Ngan tao doi tuong vi lop chi chua ham static
    private Main() {
    }

    // Nhap hoc sinh den khi nguoi dung chon N, sau do hien thi ket qua va thoat
        // Hien thi menu, xu ly lua chon den khi nguoi dung chon Exit
    public static void main(String[] args) {
        StudentController controller = new StudentController();
        int choice = 0;

        // controller.displayTitle();

        // Lap menu den khi chon 3 (Exit)
        do {
            // System.out.println(Message.MENU);
            controller.displayMenu();
            choice = inputUntilValid(Message.INPUT_CHOICE, Validation::checkChoice);

            // Xu ly theo lua chon
            switch (choice) {
                case Constants.MENU_ADD:
                    controller.addStudent(inputStudent());
                    break;
                case Constants.MENU_DISPLAY:
                    controller.displayResult();
                    break;
                default:
                    break;
            }
        } while (choice != Constants.MENU_EXIT);
    }

    // Nhap thong tin mot hoc sinh va dong goi thanh RequestDTO
    private static StudentRequestDTO inputStudent() {
        StudentRequestDTO request = new StudentRequestDTO();

        request.setName(inputString(Message.INPUT_NAME));
        request.setClasses(inputString(Message.INPUT_CLASSES));
        request.setMaths(inputMark(Message.SUBJECT_MATHS));
        request.setChemistry(inputMark(Message.SUBJECT_CHEMISTRY));
        request.setPhysics(inputMark(Message.SUBJECT_PHYSICS));

        return request;
    }

    // Lap in loi nhac va doc lai cho den khi hop le
    private static <T> T inputUntilValid(String prompt, IChecker<T> checker) {
        // Lap den khi checker khong nem loi
        while (true) {
            System.out.print(prompt);

            // Thu kiem tra chuoi vua nhap
            try {
                return checker.check(SCANNER.nextLine());
            } catch (Exception e) {
                // Sai -> in loi roi nhap lai
                System.out.println(e.getMessage());
            }
        }
    }

    // Nhap chuoi khong rong
    private static String inputString(String prompt) {
        return inputUntilValid(prompt, Validation::checkNotEmpty);
    }

    // Nhap diem mot mon hoc (loi nhac "Ten mon:")
    private static double inputMark(String subject) {
        return inputUntilValid(String.format(Message.INPUT_MARK, subject),
                input -> Validation.checkMark(input, subject));
    }

    // // Nhap lua chon Y/N
    // private static boolean inputYesNo(String prompt) {
    //     return inputUntilValid(prompt, Validation::checkYesNo);
    // }
}
