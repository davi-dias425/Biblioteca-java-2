import java.sql.*;

public class database {
    private static final String URL = "jdbc:sqlite:biblioteca.db";

    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(URL);
    }

    public static void criarTabela(){
        try (Connection conn = conectar();
             Statement st = conn.createStatement()) {

            st.execute("""
                CREATE TABLE IF NOT EXISTS livro(
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    titulo TEXT NOT NULL,
                    autor TEXT NOT NULL
                )
            """);

        } catch (Exception e){
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }
}
