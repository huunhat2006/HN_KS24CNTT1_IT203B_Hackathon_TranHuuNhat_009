package ra.presentation;

import ra.business.PlayerBusiness;

import java.util.Scanner;

public class PlayerManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PlayerBusiness playerBusiness = PlayerBusiness.getInstance();
        int choice = 0;

        while (choice != 8) {
            System.out.println("\n******************** QUẢN LÝ CỜ THỦ ********************");
            System.out.println("1. Hiển thị danh sách toàn bộ cờ thủ");
            System.out.println("2. Thêm mới cờ thủ");
            System.out.println("3. Cập nhật thông tin sinh viên theo mã cờ thủ");
            System.out.println("4. Xóa sinh viên theo mã cờ thủ");
            System.out.println("5. Tìm kiếm cờ thủ theo tên");
            System.out.println("6. Lọc danh sách cờ thủ xuất sắc (Elo >= 1500)");
            System.out.println("7. Sắp xếp danh sách sinh viên giảm dần theo Elo");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        playerBusiness.displayData();
                        break;
                    case 2:
                        playerBusiness.inputData(scanner);
                        break;
                    case 3:
                        playerBusiness.updatePlayer(scanner);
                        break;
                    case 4:
                        playerBusiness.removePlayer(scanner);
                        break;
                    case 5:
                        playerBusiness.findPlayer(scanner);
                        break;
                    case 6:
                        playerBusiness.filterPlayer();
                        break;
                    case 7:
                        playerBusiness.sortPlayer();
                        break;
                    case 8:
                        System.out.println("Hẹn gặp lại!!!");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ, mời nhập lại từ 1 đến 8!");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số nguyên hợp lệ!");
            }
        }
    }
}