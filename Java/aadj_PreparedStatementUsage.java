import java.sql.*;
public class aadj_PreparedStatementUsage
{
    public static void main(String[] args)
    {
        try
        {
            Connection conn;
            conn = DriverManager.getConnection("jdbc:sqlite::memory:");
            Statement st;
            st = conn.createStatement();
            st.executeUpdate("CREATE TABLE students (id INTEGER PRIMARY KEY, name TEXT, cgpa REAL)");
            st.close();
            PreparedStatement insert;
            insert = conn.prepareStatement("INSERT INTO students (name, cgpa) VALUES (?, ?)");
            insert.setString(1, "Rafi");
            insert.setDouble(2, 3.80);
            insert.executeUpdate();
            insert.setString(1, "Tanvir");
            insert.setDouble(2, 3.55);
            insert.executeUpdate();
            insert.setString(1, "Nabila");
            insert.setDouble(2, 3.92);
            insert.executeUpdate();
            insert.close();
            System.out.println("Inserted 3 rows");
            PreparedStatement find;
            find = conn.prepareStatement("SELECT id, name, cgpa FROM students WHERE cgpa > ?");
            find.setDouble(1, 3.6);
            ResultSet rs;
            rs = find.executeQuery();
            while (rs.next())
            {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getDouble("cgpa"));
            }
            rs.close();
            find.close();
            String evil;
            evil = "x' OR '1'='1";
            Statement unsafe;
            unsafe = conn.createStatement();
            rs = unsafe.executeQuery("SELECT name FROM students WHERE name = '" + evil + "'");
            int unsafeCount;
            unsafeCount = 0;
            while (rs.next())
            {
                unsafeCount++;
            }
            rs.close();
            unsafe.close();
            System.out.println("Rows returned with string concatenation: " + unsafeCount);
            PreparedStatement safe;
            safe = conn.prepareStatement("SELECT name FROM students WHERE name = ?");
            safe.setString(1, evil);
            rs = safe.executeQuery();
            int safeCount;
            safeCount = 0;
            while (rs.next())
            {
                safeCount++;
            }
            rs.close();
            safe.close();
            System.out.println("Rows returned with PreparedStatement: " + safeCount);
            conn.close();
        }
        catch (SQLException e)
        {
            System.out.println("A database exception occurred: " + e.getMessage());
        }
    }
}
