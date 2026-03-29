import utils.ConnectionManager;

import java.sql.SQLException;

void main() throws SQLException {
    String SQL = """
            SELECT * from users
            WHERE age BETWEEN 10 AND 20;
            """;

    try (var connection = ConnectionManager.connect();
         var statement = connection.prepareStatement(SQL)
    ) {
        statement.setInt(1, 10);
        var result = statement.executeQuery(SQL);

        List<Object> users = new ArrayList<>();
        while (result.next()) {
            users.add(result.getString("name"));
        }
    }
}
