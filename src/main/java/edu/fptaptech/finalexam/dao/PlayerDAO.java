package edu.fptaptech.finalexam.dao;

import edu.fptaptech.finalexam.model.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO extends DBContext {

    // 1. insertPlayer
    public boolean insertPlayer(Player p) {
        String sql = "INSERT INTO Player(NationalId, PlayerName, HighScore, Level) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getNationalId());
            ps.setString(2, p.getPlayerName());
            ps.setInt(3, p.getHighScore());
            ps.setInt(4, p.getLevel());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 2. deletePlayer
    public boolean deletePlayer(int playerId) {
        String sql = "DELETE FROM Player WHERE PlayerId = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, playerId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 3. displayAll
    public List<Player> displayAll() {
        List<Player> list = new ArrayList<>();
        String sql = "SELECT p.PlayerId, p.PlayerName, p.HighScore, p.Level, p.NationalId, n.NationalName " +
                "FROM Player p JOIN National n ON p.NationalId = n.NationalId";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Player p = new Player(
                        rs.getInt("PlayerId"),
                        rs.getInt("NationalId"),
                        rs.getString("PlayerName"),
                        rs.getInt("HighScore"),
                        rs.getInt("Level"),
                        rs.getString("NationalName")
                );
                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 4. displayAllByPlayerName
    public List<Player> displayAllByPlayerName(String keyword) {
        List<Player> list = new ArrayList<>();
        String sql = "SELECT p.PlayerId, p.PlayerName, p.HighScore, p.Level, p.NationalId, n.NationalName " +
                "FROM Player p JOIN National n ON p.NationalId = n.NationalId " +
                "WHERE p.PlayerName LIKE ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Player p = new Player(
                            rs.getInt("PlayerId"),
                            rs.getInt("NationalId"),
                            rs.getString("PlayerName"),
                            rs.getInt("HighScore"),
                            rs.getInt("Level"),
                            rs.getString("NationalName")
                    );
                    list.add(p);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 5. displayTop10
    public List<Player> displayTop10() {
        List<Player> list = new ArrayList<>();
        String sql = "SELECT p.PlayerId, p.PlayerName, p.HighScore, p.Level, p.NationalId, n.NationalName " +
                "FROM Player p JOIN National n ON p.NationalId = n.NationalId " +
                "ORDER BY p.HighScore DESC LIMIT 10";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Player p = new Player(
                        rs.getInt("PlayerId"),
                        rs.getInt("NationalId"),
                        rs.getString("PlayerName"),
                        rs.getInt("HighScore"),
                        rs.getInt("Level"),
                        rs.getString("NationalName")
                );
                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}