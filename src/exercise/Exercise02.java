package exercise;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Exercise02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int MAX_USERS = 100;
        // Sử dụng 4 mảng song song để lưu trữ thông tin
        String[] names = new String[MAX_USERS];
        String[] emails = new String[MAX_USERS];
        String[] phones = new String[MAX_USERS];
        String[] passwords = new String[MAX_USERS];

        int userCount = 0; // Số lượng người dùng hiện có
        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    // Nhập thông tin người dùng
                    userCount = inputUsers(scanner, names, emails, phones, passwords, userCount);
                    break;
                case "2":
                    // Chuẩn hóa họ tên
                    normalizeAllNames(names, userCount);
                    break;
                case "3":
                    // Kiểm tra email hợp lệ
                    checkAllEmails(emails, userCount);
                    break;
                case "4":
                    // Kiểm tra số điện thoại hợp lệ
                    checkAllPhones(phones, names, userCount);
                    break;
                case "5":
                    // Kiểm tra mật khẩu hợp lệ
                    checkAllPasswords(passwords, names, userCount);
                    break;
                case "6":
                    // Thoát
                    System.out.println("Đã thoát chương trình. Tạm biệt!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 6.");
            }
        }

        scanner.close();
    }

    // ==========================================================
    // CÁC HÀM XỬ LÝ CHỨC NĂNG
    // ==========================================================

    //
    private static void printMenu() {
        System.out.println("\n******* QUẢN LÝ NGƯỜI DÙNG ****************");
        System.out.println("1. Nhập thông tin người dùng");
        System.out.println("2. Chuẩn hóa họ tên");
        System.out.println("3. Kiểm tra email hợp lệ");
        System.out.println("4. Kiểm tra số điện thoại hợp lệ");
        System.out.println("5. Kiểm tra mật khẩu hợp lệ");
        System.out.println("6. Thoát");
        System.out.println("*******************************************");
    }
    // TODO: 1. Nhập thông tin người dùng
    private static int inputUsers(Scanner scanner, String[] names, String[] emails, String[] phones, String[] passwords, int userCount) {
        if (userCount >= names.length) {
            System.out.println("Danh sách đã đầy! Không thể thêm người dùng mới.");
            return userCount;
        }

        System.out.println("--- Nhập thông tin người dùng thứ " + (userCount + 1) + " ---");
        System.out.print("Họ và tên: ");
        names[userCount] = scanner.nextLine();

        System.out.print("Email: ");
        emails[userCount] = scanner.nextLine();

        System.out.print("Số điện thoại: ");
        phones[userCount] = scanner.nextLine();

        System.out.print("Mật khẩu: ");
        passwords[userCount] = scanner.nextLine();

        System.out.println("Đã thêm người dùng thành công!");
        return userCount + 1;
    }

    // TODO: 2. Chuẩn hóa họ tên
    private static void normalizeAllNames(String[] names, int userCount) {
        if (userCount == 0) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.println("--- KẾT QUẢ CHUẨN HÓA HỌ TÊN ---");
        for (int i = 0; i < userCount; i++) {
            // 1. Cắt khoảng trắng thừa
            String cleanName = names[i].trim().replaceAll("\\s+", " ");
            if (cleanName.isEmpty()) continue;

            // 2. Tách thành các từ và viết hoa chữ cái đầu mỗi từ
            String[] words = cleanName.split(" ");
            StringBuilder normalizedName = new StringBuilder();

            for (String word : words) {
                normalizedName.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }

            // Cập nhật lại vào mảng
            names[i] = normalizedName.toString().trim();
            System.out.println("Người dùng " + (i + 1) + ": " + names[i]);
        }
    }

    // TODO: 3. Kiểm tra email hợp lệ
    private static void checkAllEmails(String[] emails, int userCount) {
        if (userCount == 0) {
            System.out.println("Danh sách trống!");
            return;
        }

        final String EMAIL_PATTERN = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);

        System.out.println("--- KIỂM TRA EMAIL ---");
        for (int i = 0; i < userCount; i++) {
            Matcher matcher = pattern.matcher(emails[i]);
            String status = matcher.matches() ? "Hợp lệ" : "Không hợp lệ";
            System.out.println("Email [" + emails[i] + "]: " + status);
        }
    }

    // TODO: 4. Kiểm tra số điện thoại hợp lệ
    private static void checkAllPhones(String[] phones, String[] names, int userCount) {
        if (userCount == 0) {
            System.out.println("Danh sách trống!");
            return;
        }

        // Regex SĐT Việt Nam: Bắt đầu bằng 0, tiếp theo là 3, 5, 7, 8 hoặc 9, và kết thúc bằng 8 chữ số
        final String PHONE_PATTERN = "^0[35789][0-9]{8}$";
        Pattern pattern = Pattern.compile(PHONE_PATTERN);

        System.out.println("--- KIỂM TRA SỐ ĐIỆN THOẠI ---");
        for (int i = 0; i < userCount; i++) {
            Matcher matcher = pattern.matcher(phones[i]);
            String status = matcher.matches() ? "Hợp lệ" : "Không hợp lệ";
            System.out.println(names[i] + " - SĐT [" + phones[i] + "]: " + status);
        }
    }

    // TODO: 5. Kiểm tra mật khẩu hợp lệ
    private static void checkAllPasswords(String[] passwords, String[] names, int userCount) {
        if (userCount == 0) {
            System.out.println("Danh sách trống!");
            return;
        }

        // Regex Mật khẩu: Chữ thường, chữ hoa, số, ký tự đặc biệt, >= 8 ký tự
        final String PASSWORD_PATTERN = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).{8,}$";
        Pattern pattern = Pattern.compile(PASSWORD_PATTERN);

        System.out.println("--- KIỂM TRA MẬT KHẨU ---");
        for (int i = 0; i < userCount; i++) {
            Matcher matcher = pattern.matcher(passwords[i]);
            String status = matcher.matches() ? "Hợp lệ (Mạnh)" : "Không hợp lệ (Yếu/Sai định dạng)";
            System.out.println(names[i] + " - Mật khẩu: " + status);
        }
    }
}
