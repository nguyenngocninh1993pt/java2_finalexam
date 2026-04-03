package edu.fptaptech.finalexam;

import edu.fptaptech.finalexam.dao.PlayerDAO;
import edu.fptaptech.finalexam.dao.NationalDAO;
import edu.fptaptech.finalexam.model.National;
import edu.fptaptech.finalexam.model.Player;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PlayerDAO playerDAO = new PlayerDAO();
        NationalDAO nationalDAO = new NationalDAO();

        // Thêm quốc gia
        System.out.println("Add national: " + nationalDAO.insertNational("Korea"));

        // Thêm player
        Player p = new Player();
        p.setNationalId(1);
        p.setPlayerName("Ninh");
        p.setHighScore(999);
        p.setLevel(8);

        System.out.println("Add player: " + playerDAO.insertPlayer(p));

        // Hiển thị tất cả
        System.out.println("=== ALL PLAYERS ===");
        List<Player> all = playerDAO.displayAll();
        for (Player player : all) {
            System.out.println(player);
        }

        // Tìm theo tên
        System.out.println("=== FIND BY NAME: Player ===");
        List<Player> search = playerDAO.displayAllByPlayerName("Player");
        for (Player player : search) {
            System.out.println(player);
        }

        // Top 10
        System.out.println("=== TOP 10 ===");
        List<Player> top10 = playerDAO.displayTop10();
        for (Player player : top10) {
            System.out.println(player);
        }

        // Xóa player id = 1
        System.out.println("Delete player: " + playerDAO.deletePlayer(1));

        // Xóa national id = 4
        System.out.println("Delete national: " + nationalDAO.deleteNational(4));
    }
}