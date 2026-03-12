import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) throws Exception {

        Class.forName("org.postgresql.Driver");

        String url = "jdbc:postgresql://aws-1-sa-east-1.pooler.supabase.com:5432/postgres";
        String username = "postgres.bxobbruddunwjtzotnqi";
        String password = "umceuazulado";

        Connection con = DriverManager.getConnection(url, username, password);

        Statement stmt = con.createStatement();

        String sqlProp = "INSERT INTO proprietario (nome, cpf) VALUES (?, ?)";

        PreparedStatement pstmtProp = con.prepareStatement(sqlProp);
        pstmtProp.setString(1, "Carlos");
        pstmtProp.setString(2, "12345678900");

        int qteProp = pstmtProp.executeUpdate();

        if (qteProp >= 1) {
            System.out.println("Proprietario inserido com sucesso");
        }

        String sqlVeic = "INSERT INTO veiculo (proprietario_id, placa) VALUES (?, ?)";

        PreparedStatement pstmtVeic = con.prepareStatement(sqlVeic);
        pstmtVeic.setInt(1, 1);
        pstmtVeic.setString(2, "ABC1234");

        int qteVeic = pstmtVeic.executeUpdate();

        if (qteVeic >= 1) {
            System.out.println("Veiculo registrado");
        }

        ResultSet rs = stmt.executeQuery("SELECT * FROM proprietario");

        System.out.println("\nLista de Proprietarios:");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " - " +
                    rs.getString("nome") + " - " +
                    rs.getString("cpf")
            );
        }

        ResultSet rs2 = stmt.executeQuery(
                "SELECT proprietario.nome, veiculo.placa " +
                "FROM veiculo " +
                "JOIN proprietario ON proprietario.id = veiculo.proprietario_id"
        );

        System.out.println("\nVeiculos:");

        while (rs2.next()) {
            System.out.println(
                    rs2.getString("nome") + " - " +
                    rs2.getString("placa")
            );
        }

        con.close();
    }
}