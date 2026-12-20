import java.sql.*;
public class aadi_JdbcConnectionBasics
{
    public static void main(String[] args)
    {
        try
        {
            Connection conn;
            conn = DriverManager.getConnection("jdbc:sqlite::memory:");
            System.out.println("Connection is valid: " + conn.isValid(2));
            DatabaseMetaData meta;
            meta = conn.getMetaData();
            System.out.println("Database: " + meta.getDatabaseProductName());
            System.out.println("Driver: " + meta.getDriverName());
            System.out.println("Auto-commit: " + conn.getAutoCommit());
            Statement st;
            st = conn.createStatement();
            ResultSet rs;
            rs = st.executeQuery("SELECT 'Hello from SQLite' AS message");
            if (rs.next())
            {
                System.out.println("Query result: " + rs.getString("message"));
            }
            rs.close();
            st.close();
            conn.close();
            System.out.println("Connection closed: " + conn.isClosed());
        }
        catch (SQLException e)
        {
            System.out.println("A database exception occurred: " + e.getMessage());
        }
    }
}
