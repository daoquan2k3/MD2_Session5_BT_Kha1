package ss5;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ss5_kha1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Vui lòng nhập một địa chỉ email: ");
        String email = sc.nextLine();
        String result = checkEmail(email);
        System.out.println(result);
        sc.close();
    }
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,6}$";

    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    public static String checkEmail (String emailInput) {
        String emailDaXuLy = emailInput.trim();

        Matcher matcher = EMAIL_PATTERN.matcher(emailDaXuLy);
        if (matcher.matches()) {
            return "Email hợp lệ";
        } else {
            return "Email không hợp lệ";
        }
    }
}
