package LibraryManagementSystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {

    public String doLogin(Connection conn, String username, String password) throws SQLException {
        String query = "select * from login where user_name = ? and password = ?";

        try(PreparedStatement ps = DatabaseService.conn.prepareStatement(query)){
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    return rs.getString("user_type");
                }
            }
        }

        return null;
    }
}
