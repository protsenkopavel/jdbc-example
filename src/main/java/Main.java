import utils.ConnectionManager;

import java.sql.SQLException;

void main() throws SQLException {
    String SQL = """
            CREATE TABLE IF NOT EXISTS info
            (
                id serial primary key,
                data varchar(255)
            );
            """;

    try (var connection = ConnectionManager.connect();
         var statement = connection.createStatement()
    ) {
        System.out.println(statement.execute(SQL));
    }
}
