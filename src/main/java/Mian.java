import config.DBConfig;

import java.sql.*;

public class Mian {
    public static void main(String[] args) {
        try (Connection connection = DBConfig.getConnection()) {

            String clear_table = "DELETE FROM artists";

            try (PreparedStatement preparedStatement = connection.prepareStatement(clear_table)) {
                preparedStatement.executeUpdate();
            }

            String insert = "INSERT INTO artists (name, origin, songs_number) VALUES (?, ?, ?)";

            try (PreparedStatement preparedStatement = connection.prepareStatement(insert)) {
                preparedStatement.setString(1, "The Beatles");
                preparedStatement.setString(2, "Liverpool, England");
                preparedStatement.setInt(3, 213);

                preparedStatement.executeUpdate();
            }

            String updateOrigin = "UPDATE artists SET origin = ? WHERE id = ?";

            try (PreparedStatement preparedStatement = connection.prepareStatement(updateOrigin)) {
                preparedStatement.setNull(1, Types.VARCHAR);
                preparedStatement.setInt(2, 1);

                preparedStatement.executeUpdate();
            }

            insert = "INSERT INTO artists (name, songs_number) VALUES (?, ?)";

            try (PreparedStatement preparedStatement = connection.prepareStatement(insert)) {
                preparedStatement.setObject(1, new StringBuilder("Madonna"), Types.VARCHAR);
                preparedStatement.setObject(2, new Long(88));

                preparedStatement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
