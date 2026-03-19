package ra.entity;

import java.util.Scanner;

public class ChessPlayer {
    private String playerId;
    private String playerName;
    private int age;
    private int elo;
    public ChessPlayer() {
    }
    public ChessPlayer(String playerId, String playerName, int age, int elo) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.age = age;
        this.elo = elo;
    }
    public String getPlayerId() {
        return playerId;
    }
    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }
    public String getPlayerName() {
        return playerName;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getElo() {
        return elo;
    }
    public void setElo(int elo) {
        this.elo = elo;
    }
    public void inputData(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tên cờ thủ: ");
            this.playerName = scanner.nextLine().trim();
            if (!this.playerName.isEmpty()) {
                break;
            }
            System.out.println("Tên cờ thủ không được để trống, vui lòng nhập lại!");
        }
        while (true) {
            try {
                System.out.print("Nhập tuổi (>= 18): ");
                this.age = Integer.parseInt(scanner.nextLine());
                if (this.age >= 18) {
                    break;
                }
                System.out.println("Tuổi phải lớn hơn hoặc bằng 18!");
            } catch (NumberFormatException e) {
                System.out.println("Tuổi không hợp lệ, vui lòng nhập số nguyên!");
            }
        }
        while (true) {
            try {
                System.out.print("Nhập hệ số Elo: ");
                this.elo = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Elo không hợp lệ, vui lòng nhập số nguyên!");
            }
        }
    }
    public void displayData() {
        System.out.printf("| %-15s | %-25s | %-10d | %-10d |\n", playerId, playerName, age, elo);
    }
}