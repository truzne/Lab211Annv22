package main;

import controller.EbankController;
import utils.Validation;
import constants.Message;
import dto.LoginRequestDTO;
import java.util.ResourceBundle;
import java.util.Scanner;
import utils.BundleUtils;
import utils.CaptchaUtils;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EbankController controller = new EbankController();
        String languageCode;
        String username;
        String password;
        String captchaInput;
        String captchaTemp;
        String captchaGenerate;
        int option;
        LoginRequestDTO requestDTO;
        ResourceBundle bundle;

        // Ngon ngu mac dinh cho lan hien thi menu dau tien (truoc khi nguoi dung chon).
        BundleUtils.setLanguage(Message.LANG_VIETNAMESE);

        while (true) {

            // Lay bundle hien tai (mac dinh, hoac ngon ngu da chon o lan lap truoc do).
            bundle = BundleUtils.getBundle();
            System.out.print(bundle.getString(Message.KEY_MENU));

            try {

                System.out.print(bundle.getString(Message.KEY_MENU_CHOICE));
                option = Validation.getMenuOption(scanner.nextLine(),
                        bundle.getString(Message.KEY_ERR_INVALID_OPTION));

                if (option == 3) {
                    System.exit(0);
                }

                languageCode = (option == 1)
                        ? Message.LANG_VIETNAMESE
                        : Message.LANG_ENGLISH;

                BundleUtils.setLanguage(languageCode);
                bundle = BundleUtils.getBundle();

                username = null;
                while (username == null) {
                    try {
                        System.out.print(bundle.getString(Message.KEY_USERNAME));
                        username = Validation.getUsername(scanner.nextLine(),
                                bundle.getString(Message.KEY_USERNAME_ERROR));
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }

                password = null;
                while (password == null) {
                    try {
                        System.out.print(bundle.getString(Message.KEY_PASSWORD));
                        password = Validation.getPassword(scanner.nextLine(),
                                bundle.getString(Message.KEY_PASSWORD_ERROR));
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }

                captchaInput = null;
                while (captchaInput == null) {

                    captchaGenerate = CaptchaUtils.generateCaptcha();
                    System.out.println(new StringBuilder()
                            .append(bundle.getString(Message.KEY_CAPTCHA))
                            .append(captchaGenerate)
                            .toString());

                    try {
                        System.out.print(bundle.getString(Message.KEY_CAPTCHA_INPUT));
                        captchaTemp = Validation.getCaptcha(scanner.nextLine(),
                                bundle.getString(Message.KEY_CAPTCHA_ERROR));

                        if (controller.isCaptchaMatch(captchaGenerate, captchaTemp)) {
                            captchaInput = captchaTemp;
                        } else {
                            System.out.println(bundle.getString(Message.KEY_CAPTCHA_ERROR));
                        }

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }

                requestDTO = new LoginRequestDTO(username, password, captchaInput, languageCode);
                controller.setLoginRequestDTO(requestDTO);
                controller.processLogin(
                        bundle.getString(Message.KEY_LOGIN_SUCCESS),
                        bundle.getString(Message.KEY_LOGIN_FAIL));

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
