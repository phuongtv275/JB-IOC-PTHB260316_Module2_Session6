package exercise;

import java.util.Arrays;
import java.util.Scanner;

public class Exercise01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Khai báo mảng chứa tối đa 100 sinh viên
        int MAX_STUDENTS = 100;
        double[] grades = new double[MAX_STUDENTS];
        int studentCount = 0; // Biến đếm số lượng sinh viên thực tế

        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    // Nhập danh sách điểm sinh viên
                    studentCount = inputGrades(scanner, grades, studentCount);
                    break;
                case "2":
                    // In danh sách điểm
                    printGrades(grades, studentCount);
                    break;
                case "3":
                    // Tính điểm trung bình của các sinh viên
                    calculateAverage(grades, studentCount);
                    break;
                case "4":
                    // Tìm điểm cao nhất và thấp nhất
                    findMinMax(grades, studentCount);
                    break;
                case "5":
                    // Đếm số lượng sinh viên đạt và trượt
                    countPassFail(grades, studentCount);
                    break;
                case "6":
                    // Sắp xếp điểm tăng dần
                    sortGrades(grades, studentCount);
                    break;
                case "7":
                    // Thống kê số lượng sinh viên giỏi và xuất sắc
                    countGoodExcellent(grades, studentCount);
                    break;
                case "8":
                    // Thoát
                    System.out.println("Đã thoát chương trình. Tạm biệt!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 8.");
            }
        }

        scanner.close();
    }

    // ==========================================================
    // CÁC HÀM XỬ LÝ CHỨC NĂNG
    // ==========================================================
    // TODO: Menu lựa chọn
    private static void printMenu() {
        System.out.println("\n************* QUẢN LÝ ĐIỂM SV *************");
        System.out.println("1. Nhập danh sách điểm sinh viên");
        System.out.println("2. In danh sách điểm");
        System.out.println("3. Tính điểm trung bình của các sinh viên");
        System.out.println("4. Tìm điểm cao nhất và thấp nhất");
        System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
        System.out.println("6. Sắp xếp điểm tăng dần");
        System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
        System.out.println("8. Thoát");
        System.out.println("*******************************************");
    }

    // TODO: 1. Nhập danh sách điểm sinh viên
    private static int inputGrades(Scanner scanner, double[] grades, int studentCount) {
        System.out.print("Bạn muốn nhập điểm cho bao nhiêu sinh viên? ");
        int n = 0;
        try {
            n = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Số lượng phải là một số nguyên hợp lệ.");
            return studentCount;
        }

        if (studentCount + n > grades.length) {
            System.out.println("Không đủ dung lượng! Mảng chỉ còn trống " + (grades.length - studentCount) + " vị trí.");
            return studentCount;
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập điểm sinh viên thứ " + (studentCount + 1) + ": ");
            try {
                double grade = Double.parseDouble(scanner.nextLine());
                if (grade < 0 || grade > 10) {
                    System.out.println("Điểm không hợp lệ (phải từ 0 đến 10). Vui lòng nhập lại.");
                    i--; // Lùi lại 1 bước để nhập lại điểm bị lỗi
                } else {
                    grades[studentCount] = grade;
                    studentCount++;
                }
            } catch (NumberFormatException e) {
                System.out.println("Định dạng điểm không hợp lệ. Vui lòng nhập số.");
                i--; // Lùi lại để nhập lại
            }
        }
        System.out.println("Nhập danh sách điểm thành công!");
        return studentCount;
    }

    // TODO: 2. In danh sách điểm
    private static void printGrades(double[] grades, int studentCount) {
        if (studentCount == 0) {
            System.out.println("Danh sách điểm trống.");
            return;
        }
        System.out.println("Danh sách điểm sinh viên:");
        for (int i = 0; i < studentCount; i++) {
            System.out.println("Sinh viên " + (i + 1) + ": " + grades[i]);
        }
    }

    // TODO: 3. Tính điểm trung bình của các sinh viên
    private static void calculateAverage(double[] grades, int studentCount) {
        if (studentCount == 0) {
            System.out.println("Danh sách điểm trống, không thể tính trung bình.");
            return;
        }
        double sum = 0;
        for (int i = 0; i < studentCount; i++) {
            sum += grades[i];
        }
        double average = sum / studentCount;
        // In ra điểm trung bình làm tròn 2 chữ số thập phân
        System.out.printf("Điểm trung bình của các sinh viên là: %.2f\n", average);
    }

    // TODO: 4. Tìm điểm cao nhất và thấp nhất
    private static void findMinMax(double[] grades, int studentCount) {
        if (studentCount == 0) {
            System.out.println("Danh sách điểm trống.");
            return;
        }
        double max = grades[0];
        double min = grades[0];

        for (int i = 1; i < studentCount; i++) {
            if (grades[i] > max) {
                max = grades[i];
            }
            if (grades[i] < min) {
                min = grades[i];
            }
        }
        System.out.println("Điểm cao nhất: " + max);
        System.out.println("Điểm thấp nhất: " + min);
    }

    // TODO: 5. Đếm số lượng sinh viên đạt và trượt
    private static void countPassFail(double[] grades, int studentCount) {
        if (studentCount == 0) {
            System.out.println("Danh sách điểm trống.");
            return;
        }
        int pass = 0, fail = 0;
        for (int i = 0; i < studentCount; i++) {
            if (grades[i] >= 5.0) {
                pass++;
            } else {
                fail++;
            }
        }
        System.out.println("Số sinh viên ĐẠT (>= 5): " + pass);
        System.out.println("Số sinh viên TRƯỢT (< 5): " + fail);
    }

    // TODO: 6. Sắp xếp điểm tăng dần
    private static void sortGrades(double[] grades, int studentCount) {
        if (studentCount == 0) {
            System.out.println("Danh sách điểm trống, không có gì để sắp xếp.");
            return;
        }
        // Nhớ lại bài trước: Chỉ sắp xếp phần mảng có chứa dữ liệu thực tế
        Arrays.sort(grades, 0, studentCount);
        System.out.println("Đã sắp xếp danh sách điểm tăng dần. (Vào chức năng 2 để xem)");
    }

    // TODO: 7. Thống kê số lượng sinh viên giỏi và xuất sắc
    private static void countGoodExcellent(double[] grades, int studentCount) {
        if (studentCount == 0) {
            System.out.println("Danh sách điểm trống.");
            return;
        }
        int count = 0;
        for (int i = 0; i < studentCount; i++) {
            if (grades[i] >= 8.0) {
                count++;
            }
        }
        System.out.println("Số lượng sinh viên xếp loại GIỎI và XUẤT SẮC (>= 8): " + count);
    }
}
