import java.sql.*;

public class SpaceAgencyJDBC {

    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "system";
        String password = "root";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();

            // CREATE TABLE
            try {
                stmt.executeUpdate(
                    "CREATE TABLE SpaceAgency (" +
                    "agency_id NUMBER PRIMARY KEY, " +
                    "name VARCHAR2(50), " +
                    "country VARCHAR2(50), " +
                    "founded_year NUMBER)"
                );
                System.out.println("Table Created Successfully");
            } catch (Exception e) {
                System.out.println("Table already exists");
            }

            // INSERT DATA 
            stmt.executeUpdate("INSERT INTO SpaceAgency VALUES (1, 'NASA', 'USA', 1958)");
            stmt.executeUpdate("INSERT INTO SpaceAgency VALUES (2, 'ISRO', 'India', 1969)");
            stmt.executeUpdate("INSERT INTO SpaceAgency VALUES (3, 'ESA', 'Europe', 1975)");
            stmt.executeUpdate("INSERT INTO SpaceAgency VALUES (4, 'JAXA', 'Japan', 2003)");
            stmt.executeUpdate("INSERT INTO SpaceAgency VALUES (5, 'CNSA', 'China', 1993)");

            System.out.println("\nInserted records: NASA, ISRO, ESA, JAXA, CNSA");
            display(stmt);

            // 🔹 UPDATE
            stmt.executeUpdate("UPDATE SpaceAgency SET country='Bharat' WHERE agency_id=2");

            System.out.println("\nUpdated record: ISRO country changed to Bharat");
            display(stmt);

            // 🔹 DELETE
            stmt.executeUpdate("DELETE FROM SpaceAgency WHERE agency_id=3");

            System.out.println("\nDeleted record: ESA (agency_id = 3)");
            display(stmt);

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Display method
    public static void display(Statement stmt) throws SQLException {
        ResultSet rs = stmt.executeQuery("SELECT * FROM SpaceAgency");

        System.out.println("ID  Name   Country   Year");

        while (rs.next()) {
            System.out.println(
                rs.getInt(1) + "   " +
                rs.getString(2) + "   " +
                rs.getString(3) + "   " +
                rs.getInt(4)
            );
        }
    }
}