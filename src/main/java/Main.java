import utils.ConnectionManager;

import java.sql.SQLException;

void main() throws SQLException {
    try (var connection = ConnectionManager.connect()) {
        System.out.println(connection.getTransactionIsolation());
    }
}
