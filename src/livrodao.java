import java.sql.*;
import java.util.ArrayList;

public class livrodao {

    public static void inserir(Livro l){
        try (Connection conn = database.conectar();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO livro(titulo, autor) VALUES (?, ?)")) {

            ps.setString(1, l.getTitulo());
            ps.setString(2, l.getAutor());
            ps.executeUpdate();

        } catch (Exception e){
            System.out.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public static ArrayList<Livro> listar(){
        ArrayList<Livro> lista = new ArrayList<>();

        try (Connection conn = database.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM livro")){

            while(rs.next()){
                lista.add(new Livro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor")
                ));
            }

        } catch (Exception e){
            System.out.println("Erro ao listar: " + e.getMessage());
        }

        return lista;
    }
}

