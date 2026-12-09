import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class conectaDAO {
    public Connection connectDB() throws SQLException {
        String url = System.getenv("UC11_DB_URL");
        String usuario = System.getenv("UC11_DB_USER");
        String senha = System.getenv("UC11_DB_PASSWORD");
        if (url == null || url.isBlank()) {
            url = "jdbc:mysql://localhost:3306/uc11";
        }
        if (usuario == null || usuario.isBlank()) {
            usuario = "root";
        }
        if (senha == null) {
            senha = "";
        }
        return DriverManager.getConnection(url, usuario, senha);
    }
}