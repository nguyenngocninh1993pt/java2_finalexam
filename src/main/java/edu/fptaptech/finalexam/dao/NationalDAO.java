package edu.fptaptech.finalexam.dao;

import edu.fptaptech.finalexam.model.National;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class NationalDAO extends DBContext {

    public boolean insertNational(String nationalName) {
        String sql = "INSERT INTO National(NationalName) VALUES (?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nationalName);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteNational(int nationalId) {
        String sql = "DELETE FROM National WHERE NationalId = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, nationalId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<National> getAllNational() {
        List<National> list = new ArrayList<>();
        String sql = "SELECT * FROM National";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                National n = new National(
                        rs.getInt("NationalId"),
                        rs.getString("NationalName")
                );
                list.add(n);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
