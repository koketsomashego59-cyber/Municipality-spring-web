package View;

import JDBC.municipalSystem;
import Model.Data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Service {

    // adding
    public void addResident(Data m) throws SQLException {
        String sql = "INSERT INTO residents "
                + "(citizen_first_name, citizen_last_name, request_type, description, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = municipalSystem.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getCitizenFirstName());
            ps.setString(2, m.getCitizenLastName());
            ps.setString(3, m.getRequestType());
            ps.setString(4, m.getDescription());
            ps.setString(5, m.getStatus());
            ps.executeUpdate();
        }
    }

    // reading
    public List<Data> getAllResident() throws SQLException {
        String sql = "SELECT request_id, citizen_first_name, citizen_last_name, request_type, description, "
                + "status FROM residents ORDER BY request_id DESC";
        List<Data> list = new ArrayList<>();

        try (Connection conn = municipalSystem.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Data(
                        rs.getInt("request_id"),
                        rs.getString("citizen_first_name"),
                        rs.getString("citizen_last_name"),
                        rs.getString("request_type"),
                        rs.getString("description"),
                        rs.getString("status")));
            }
        }
        return list;
    }

    // deleting (by the unique auto-increment id, not the identity number)
    public int deleteResident(Integer requestId) throws SQLException {
        String sql = "DELETE FROM residents WHERE request_id = ?";

        try (Connection conn = municipalSystem.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, requestId);
            return ps.executeUpdate();
        }
    }
}
