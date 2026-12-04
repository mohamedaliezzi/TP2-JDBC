package testjdbc;
import java.sql.*;

public class TestJDBC {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/isimm_lab2";
        String user = "root";
        String password = "root";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Connexion réussie !");

            String sqlInsert = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";

            PreparedStatement ps1 = con.prepareStatement(sqlInsert);

            ps1.setString(1, "Ahmed");
            ps1.setString(2, "GL");
            ps1.setDouble(3, 13.5);

            int insertRows = ps1.executeUpdate();

            System.out.println("INSERT : " + insertRows + " ligne(s) ajoutée(s)");

            ps1.close();

            String sqlUpdate = "UPDATE students SET grade = ? WHERE name = ?";

            PreparedStatement ps2 = con.prepareStatement(sqlUpdate);

            ps2.setDouble(1, 18.0);
            ps2.setString(2, "Ahmed");

            int updateRows = ps2.executeUpdate();

            System.out.println("UPDATE : " + updateRows + " ligne(s) modifiée(s)");

            ps2.close();

            String sqlDelete = "DELETE FROM students WHERE name = ?";

            PreparedStatement ps3 = con.prepareStatement(sqlDelete);

            ps3.setString(1, "Ahmed");

            int deleteRows = ps3.executeUpdate();

            System.out.println("DELETE : " + deleteRows + " ligne(s) supprimée(s)");

            ps3.close();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("\nListe finale des étudiants :");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("section") + " | " +
                    rs.getDouble("grade")
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}