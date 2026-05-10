package exercise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Exercise03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> plates = new ArrayList<>();
        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    // Thêm các biển số xe
                    addPlates(scanner, plates);
                    break;
                case "2":
                    // Hiển thị danh sách biển số xe
                    displayPlates(plates);
                    break;
                case "3":
                    // Tìm kiếm biển số xe (Chính xác)
                    searchExactPlate(scanner, plates);
                    break;
                case "4":
                    // Tìm biển số xe theo mã tỉnh
                    searchByProvinceCode(scanner, plates);
                    break;
                case "5":
                    // Sắp xếp biển số xe tăng dần
                    sortPlates(plates);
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

    private static void printMenu() {
        System.out.println("\n******** QUẢN LÝ BIỂN SỐ XE ****************");
        System.out.println("1. Thêm các biển số xe");
        System.out.println("2. Hiển thị danh sách biển số xe");
        System.out.println("3. Tìm kiếm biển số xe (Chính xác)");
        System.out.println("4. Tìm biển số xe theo mã tỉnh");
        System.out.println("5. Sắp xếp biển số xe tăng dần");
        System.out.println("6. Thoát");
        System.out.println("********************************************");
    }
    // TODO: 1. Thêm các biển số xe
    private static void addPlates(Scanner scanner, ArrayList<String> plates) {
        System.out.println("--- Thêm biển số xe ---");
        System.out.println("(Nhập '0' hoặc để trống rồi ấn Enter để dừng thêm)");

        // Regex: 2 số + 1 chữ cái in hoa + dấu gạch ngang + 3 số + dấu chấm + 2 số
        // Ví dụ khớp: 30F-123.45
        final String PLATE_PATTERN = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";
        Pattern pattern = Pattern.compile(PLATE_PATTERN, Pattern.CASE_INSENSITIVE);

        while (true) {
            System.out.print("Nhập biển số xe (VD: 30F-123.45): ");
            String plate = scanner.nextLine().trim();

            if (plate.isEmpty() || plate.equals("0")) {
                break;
            }

            // Kiểm tra định dạng bằng Regex
            if (!pattern.matcher(plate).matches()) {
                System.out.println("Lỗi: Định dạng không hợp lệ! Hãy nhập theo mẫu 30F-123.45");
                continue; // Bỏ qua lượt này, cho phép nhập lại
            }

            plates.add(plate.toUpperCase());
            System.out.println("Đã thêm: " + plate.toUpperCase());
        }
        System.out.println("Hoàn tất việc thêm biển số.");
    }

    // TODO: 2. Hiển thị danh sách biển số xe
    private static void displayPlates(ArrayList<String> plates) {
        if (plates.isEmpty()) {
            System.out.println("Danh sách biển số xe đang trống.");
            return;
        }

        System.out.println("--- DANH SÁCH BIỂN SỐ XE ---");
        for (int i = 0; i < plates.size(); i++) {
            System.out.println((i + 1) + ". " + plates.get(i));
        }
    }

    // TODO: 3. Tìm kiếm biển số xe (Chính xác)
    private static void searchExactPlate(Scanner scanner, ArrayList<String> plates) {
        if (plates.isEmpty()) {
            System.out.println("Danh sách trống, không thể tìm kiếm.");
            return;
        }

        System.out.print("Nhập chính xác biển số xe cần tìm: ");
        String keyword = scanner.nextLine().trim();
        boolean found = false;

        System.out.println("--- KẾT QUẢ TÌM KIẾM ---");
        for (String plate : plates) {
            // Thay vì dùng .contains, ta dùng .equalsIgnoreCase để kiểm tra bằng nhau tuyệt đối
            if (plate.equalsIgnoreCase(keyword)) {
                System.out.println("- Đã tìm thấy: " + plate);
                found = true;
                break; // Vì là tìm chính xác, tìm thấy 1 xe là có thể thoát vòng lặp ngay
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy biển số '" + keyword + "' trong hệ thống.");
        }
    }

    // TODO: 4. Tìm biển số xe theo mã tỉnh
    private static void searchByProvinceCode(Scanner scanner, ArrayList<String> plates) {
        if (plates.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }

        System.out.print("Nhập mã tỉnh (2 chữ số, VD: 29, 51, 16...): ");
        String provinceCode = scanner.nextLine().trim();

        if (provinceCode.length() != 2) {
            System.out.println("Mã tỉnh không hợp lệ! (Phải gồm 2 chữ số).");
            return;
        }

        // Gọi hàm phụ để lấy tên tỉnh
        String provinceName = getProvinceName(provinceCode);

        boolean found = false;
        System.out.println("--- BIỂN SỐ THUỘC TỈNH/TP: " + provinceName.toUpperCase() + " (MÃ " + provinceCode + ") ---");

        for (String plate : plates) {
            if (plate.startsWith(provinceCode)) {
                System.out.println("- " + plate);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có biển số nào thuộc mã tỉnh " + provinceCode + ".");
        }
    }

    // TODO: 5. Sắp xếp biển số xe tăng dần
    private static void sortPlates(ArrayList<String> plates) {
        if (plates.isEmpty()) {
            System.out.println("Danh sách trống, không có gì để sắp xếp.");
            return;
        }

        Collections.sort(plates);
        System.out.println("Đã sắp xếp biển số xe theo thứ tự tăng dần.");
    }

    // TODO: HÀM PHỤ: Dịch mã tỉnh sang tên tỉnh
    private static String getProvinceName(String code) {
        switch (code) {
            case "29": case "30": case "31": case "32": case "33": case "40":
                return "Hà Nội";
            case "50": case "51": case "52": case "53": case "54": case "55": case "56": case "57": case "58": case "59":
                return "TP. Hồ Chí Minh";
            case "16":
                return "Hải Phòng";
            case "17":
                return "Thái Bình";
            case "43":
                return "Đà Nẵng";
            case "65":
                return "Cần Thơ";
            default:
                return "Tỉnh khác";
        }
    }
}
