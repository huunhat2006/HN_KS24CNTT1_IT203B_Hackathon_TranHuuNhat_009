package ra.business;

import ra.entity.ChessPlayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PlayerBusiness {
    private static PlayerBusiness instance;
    private List<ChessPlayer> chessPlayers;

    private PlayerBusiness() {
        chessPlayers = new ArrayList<>();
    }

    public static PlayerBusiness getInstance() {
        if (instance == null) {
            instance = new PlayerBusiness();
        }
        return instance;
    }

//    1. Hiển thị danh sách cờ thủ
    public void displayData() {
        if (chessPlayers.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("| %-15s | %-25s | %-10s | %-10s |\n", "Mã cờ thủ", "Tên cờ thủ", "Tuổi", "Elo");
        System.out.println("-------------------------------------------------------------------------");
        chessPlayers.forEach(ChessPlayer::displayData);
        System.out.println("-------------------------------------------------------------------------");
    }

//2. Thêm mới cờ thủ
    public void inputData(Scanner scanner) {
        boolean isContinue = true;
        while (isContinue) {
            ChessPlayer player = new ChessPlayer();
            String id = "";
            while (true) {
                System.out.print("Nhập mã cờ thủ: ");
                id = scanner.nextLine().trim();
                if (id.isEmpty()) {
                    System.out.println("Mã cờ thủ không được để trống, vui lòng nhập lại!");
                    continue;
                }
                final String checkId = id;
                boolean exists = chessPlayers.stream()
                        .anyMatch(p -> p.getPlayerId().equalsIgnoreCase(checkId));
                if (exists) {
                    System.out.println("Mã cờ thủ đã tồn tại!");
                } else {
                    break;
                }
            }
            player.setPlayerId(id);
            player.inputData(scanner);
            chessPlayers.add(player);
            System.out.print("Bạn có muốn thêm tiếp không? (Y/N): ");
            String choice = scanner.nextLine();
            if (!choice.equalsIgnoreCase("Y")) {
                isContinue = false;
            }
        }
    }

//    3. Cập nhật thông tin sinh viên theo mã cờ thủ
    public void updatePlayer(Scanner scanner) {
        System.out.print("Nhập mã cờ thủ cần cập nhật: ");
        String id = scanner.nextLine().trim();
        Optional<ChessPlayer> optPlayer = chessPlayers.stream().filter(p -> p.getPlayerId().equalsIgnoreCase(id)).findFirst();
        if (optPlayer.isPresent()) {
            ChessPlayer player = optPlayer.get();
            boolean isUpdating = true;
            while (isUpdating) {
                System.out.println("\nChọn thông tin muốn cập nhật:");
                System.out.println("1. Cập nhật tên");
                System.out.println("2. Cập nhật tuổi");
                System.out.println("3. Cập nhật Elo");
                System.out.println("4. Thoát cập nhật");
                System.out.print("Lựa chọn của bạn: ");
                String choice = scanner.nextLine();
                switch (choice) {
                    case "1":
                        while (true) {
                            System.out.print("Nhập tên mới: ");
                            String newName = scanner.nextLine().trim();
                            if (!newName.isEmpty()) {
                                player.setPlayerName(newName);
                                System.out.println("Cập nhật tên thành công!");
                                break;
                            }
                            System.out.println("Tên cờ thủ không được để trống, vui lòng nhập lại!");
                        }
                        break;
                    case "2":
                        while (true) {
                            try {
                                System.out.print("Nhập tuổi mới (>= 18): ");
                                int newAge = Integer.parseInt(scanner.nextLine());
                                if (newAge >= 18) {
                                    player.setAge(newAge);
                                    System.out.println("Cập nhật tuổi thành công!");
                                    break;
                                }
                                System.out.println("Tuổi phải lớn hơn hoặc bằng 18!");
                            } catch (NumberFormatException e) {
                                System.out.println("Vui lòng nhập số nguyên!");
                            }
                        }
                        break;
                    case "3":
                        while (true) {
                            try {
                                System.out.print("Nhập Elo mới: ");
                                player.setElo(Integer.parseInt(scanner.nextLine()));
                                System.out.println("Cập nhật Elo thành công!");
                                break;
                            } catch (NumberFormatException e) {
                                System.out.println("Vui lòng nhập số nguyên!");
                            }
                        }
                        break;
                    case "4":
                        isUpdating = false;
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            }
        } else {
            System.out.println("Mã cờ thủ không tồn tại trong hệ thống");
        }
    }
//    4. Xóa sinh viên theo mã cờ thủ
    public void removePlayer(Scanner scanner) {
        System.out.print("Nhập mã cờ thủ cần xóa: ");
        String id = scanner.nextLine().trim();
        boolean removed = chessPlayers.removeIf(p -> p.getPlayerId().equalsIgnoreCase(id));
        if (!removed) {
            System.out.println("Mã cờ thủ không tồn tại trong hệ thống");
        } else {
            System.out.println("Xóa thành công!");
        }
    }

//    5. Tìm kiếm cờ thủ theo tên
    public void findPlayer(Scanner scanner) {
        System.out.print("Nhập tên cờ thủ cần tìm: ");
        String name = scanner.nextLine().trim();
        List<ChessPlayer> result = chessPlayers.stream().filter(p -> p.getPlayerName().equalsIgnoreCase(name)).collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy cờ thủ nào!");
        } else {
            System.out.println("Tìm thấy " + result.size() + " cờ thủ:");
            System.out.println("-------------------------------------------------------------------------");
            System.out.printf("| %-15s | %-25s | %-10s | %-10s |\n", "Mã cờ thủ", "Tên cờ thủ", "Tuổi", "Elo");
            System.out.println("-------------------------------------------------------------------------");
            result.forEach(ChessPlayer::displayData);
            System.out.println("-------------------------------------------------------------------------");
        }
    }

//    6. Lọc danh sách cờ thủ xuất sắc (Elo >= 1500)
    public void filterPlayer() {
        List<ChessPlayer> result = chessPlayers.stream().filter(p -> p.getElo() >= 1500).collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("Lỗi: Không có cờ thủ nào có Elo >= 1500!");
        } else {
            System.out.println("-------------------------------------------------------------------------");
            System.out.printf("| %-15s | %-25s | %-10s | %-10s |\n", "Mã cờ thủ", "Tên cờ thủ", "Tuổi", "Elo");
            System.out.println("-------------------------------------------------------------------------");
            result.forEach(ChessPlayer::displayData);
            System.out.println("-------------------------------------------------------------------------");
        }
    }
//    7. Sắp xếp danh sách sinh viên giảm dần theo Elo
    public void sortPlayer() {
        List<ChessPlayer> result = chessPlayers.stream().sorted((p1, p2) -> Integer.compare(p2.getElo(), p1.getElo())).collect(Collectors.toList());
        if (result.isEmpty()) {
            System.out.println("Danh sách rỗng!");
        } else {
            System.out.println("-------------------------------------------------------------------------");
            System.out.printf("| %-15s | %-25s | %-10s | %-10s |\n", "Mã cờ thủ", "Tên cờ thủ", "Tuổi", "Elo");
            System.out.println("-------------------------------------------------------------------------");
            result.forEach(ChessPlayer::displayData);
            System.out.println("-------------------------------------------------------------------------");
        }
    }
}