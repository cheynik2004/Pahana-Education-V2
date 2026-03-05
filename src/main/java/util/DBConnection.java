package util;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Database connection utility.
 * Update DB_NAME, USER, and PASSWORD to match your setup.
 * The default database name is "pahana_education" but can be changed to
 * "pahana_edu" (original edu project) or "pahanaedubookshop" (original bookshop).
 */
public class DBConnection {
    private static final String DB_NAME   = "pahana_education";
    private static final String URL       = "jdbc:mysql://localhost:3306/" + DB_NAME
                                          + "?useSSL=false&serverTimezone=UTC";
    private static final String USER      = "root";
    private static final String PASSWORD  = "root";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
