import java.sql.*;
public class aadk_CrudOperationsWithJdbc
{
    public static void main(String[] args)
    {
        try
        {
            Connection conn;
            conn = DriverManager.getConnection("jdbc:sqlite::memory:");
            createTable(conn);
            insertStudent(conn, "Rafi", 3.80);
            insertStudent(conn, "Tanvir", 3.55);
            insertStudent(conn, "Nabila", 3.92);
            System.out.println("After inserts:");
            listStudents(conn);
            System.out.println("Total students: " + countStudents(conn));
            int changed;
            changed = updateCgpa(conn, 2, 3.70);
            System.out.println("Rows updated: " + changed);
            changed = updateCgpa(conn, 99, 4.00);
            System.out.println("Rows updated for a missing id: " + changed);
            System.out.println("After update:");
            listStudents(conn);
            changed = deleteStudent(conn, 1);
            System.out.println("Rows deleted: " + changed);
            System.out.println("After delete:");
            listStudents(conn);
            System.out.println("Total students: " + countStudents(conn));
            conn.close();
        }
        catch (SQLException e)
        {
            System.out.println("A database exception occurred: " + e.getMessage());
        }
    }
    static void createTable(Connection conn) throws SQLException
    {
        Statement st;
        st = conn.createStatement();
        st.executeUpdate("CREATE TABLE students (id INTEGER PRIMARY KEY, name TEXT, cgpa REAL)");
        st.close();
    }
    static void insertStudent(Connection conn, String name, double cgpa) throws SQLException
    {
        PreparedStatement ps;
        ps = conn.prepareStatement("INSERT INTO students (name, cgpa) VALUES (?, ?)");
        ps.setString(1, name);
        ps.setDouble(2, cgpa);
        ps.executeUpdate();
        ps.close();
    }
    static void listStudents(Connection conn) throws SQLException
    {
        Statement st;
        st = conn.createStatement();
        ResultSet rs;
        rs = st.executeQuery("SELECT id, name, cgpa FROM students ORDER BY id");
        while (rs.next())
        {
            System.out.println("  " + rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getDouble("cgpa"));
        }
        rs.close();
        st.close();
    }
    static int countStudents(Connection conn) throws SQLException
    {
        Statement st;
        st = conn.createStatement();
        ResultSet rs;
        rs = st.executeQuery("SELECT COUNT(*) FROM students");
        rs.next();
        int total;
        total = rs.getInt(1);
        rs.close();
        st.close();
        return total;
    }
    static int updateCgpa(Connection conn, int id, double cgpa) throws SQLException
    {
        PreparedStatement ps;
        ps = conn.prepareStatement("UPDATE students SET cgpa = ? WHERE id = ?");
        ps.setDouble(1, cgpa);
        ps.setInt(2, id);
        int rows;
        rows = ps.executeUpdate();
        ps.close();
        return rows;
    }
    static int deleteStudent(Connection conn, int id) throws SQLException
    {
        PreparedStatement ps;
        ps = conn.prepareStatement("DELETE FROM students WHERE id = ?");
        ps.setInt(1, id);
        int rows;
        rows = ps.executeUpdate();
        ps.close();
        return rows;
    }
}
