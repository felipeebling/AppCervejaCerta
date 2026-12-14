import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

public class CervejaDao {

    private Connection conexao;

    public CervejaDao() {
        this.conexao = Banco.getConexao();
    }

    public boolean adicionar(Cerveja c) {

        String sql = "insert into cerveja (nome, tipo, teorAlcolico, "
                + "ibu, paisOrigem, fabricante, dataDesgustacao, localDesgustacao, "
                + "avaliacao, comentarios, idUsuario) values (?,?,?,?,?,?,?,?,?,?,?)";

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getTipo());
            stmt.setDouble(3, c.getTeorAlcolico());
            stmt.setInt(4, c.getIbu());
            stmt.setString(5, c.getPaisOrigem());
            stmt.setString(6, c.getFabricante());
            stmt.setString(7, c.getDataDesgustacao());
            stmt.setString(8, c.getLocalDesgustacao());
            stmt.setDouble(9, c.getAvaliacao());
            stmt.setString(10, c.getComentarios());
            stmt.setInt(11, c.getIdUsuario());

            stmt.executeUpdate();
            stmt.close();

            return true;

        } catch (SQLException e) {
            System.out.print(e);
            return false;
        }
    }

    public boolean alteraCerveja(Cerveja c) {

        String sql = "update cerveja set nome = ?, tipo = ?, "
                + "teorAlcolico = ?, ibu = ?, paisOrigem = ?, fabricante = ?, "
                + "dataDesgustacao = ?, localDesgustacao = ?, "
                + "avaliacao = ?, comentarios = ? "
                + "where id = ? and idUsuario = ?";

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getTipo());
            stmt.setDouble(3, c.getTeorAlcolico());
            stmt.setInt(4, c.getIbu());
            stmt.setString(5, c.getPaisOrigem());
            stmt.setString(6, c.getFabricante());
            stmt.setString(7, c.getDataDesgustacao());
            stmt.setString(8, c.getLocalDesgustacao());
            stmt.setDouble(9, c.getAvaliacao());
            stmt.setString(10, c.getComentarios());
            stmt.setInt(11, c.getId());
            stmt.setInt(12, c.getIdUsuario());

            int retorno = stmt.executeUpdate();
            stmt.close();

            return retorno > 0;

        } catch (SQLException e) {
            System.out.print(e);
            return false;
        }
    }

    public boolean excluir(int id, int idUsuario) {

        String sql = "delete from cerveja where id = ? and idUsuario = ?";

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setInt(1, id);
            stmt.setInt(2, idUsuario);

            int retorno = stmt.executeUpdate();
            stmt.close();

            return retorno > 0;

        } catch (SQLException e) {
            System.out.print(e);
            return false;
        }
    }

    public LinkedList<Cerveja> listar(int idUsuario) {

        String sql = "select * from cerveja where idUsuario = ?";

        LinkedList<Cerveja> lista = new LinkedList<Cerveja>();

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setInt(1, idUsuario);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Cerveja c = new Cerveja(
                    rs.getString("nome"),
                    rs.getString("tipo"),
                    rs.getDouble("teorAlcolico"),
                    rs.getInt("ibu"),
                    rs.getString("paisOrigem"),
                    rs.getString("fabricante"),
                    rs.getString("dataDesgustacao"),
                    rs.getString("localDesgustacao"),
                    rs.getDouble("avaliacao"),
                    rs.getString("comentarios")
                );

                c.setId(rs.getInt("id"));
                c.setIdUsuario(rs.getInt("idUsuario"));

                lista.add(c);
            }

            rs.close();
            stmt.close();

            return lista;

        } catch (SQLException e) {
        	System.out.print(e);
            throw new RuntimeException(e);
        }
    }
    
    
    
    public LinkedList<Cerveja> pesquisar(int idUsuario, String nome,
            String tipo, String data, String pais, Double avaliacao) {
    	
    	//System.out.print("dentro do metodo");
        String sql = "select * from cerveja where idUsuario = ?";

        if (nome != null && !nome.isEmpty()) 
            sql += " and nome like ?";
        

        if (tipo != null && !tipo.isEmpty()) 
            sql += " and tipo = ?";
         

        if (data != null && !data.isEmpty()) 
            sql += " and dataDesgustacao = ?";
          

        if (pais != null && !pais.isEmpty()) 
            sql += " and paisOrigem = ?";
        

        if (avaliacao != null) 
            sql += " and avaliacao >= ?";
        

        LinkedList<Cerveja> lista = new LinkedList<Cerveja>();

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setInt(1, idUsuario);

            int i = 2;

            if (nome != null && !nome.isEmpty()) {
                stmt.setString(i, "%" + nome + "%");
                i++;
            }

            if (tipo != null && !tipo.isEmpty()) {
                stmt.setString(i, tipo);
                i++;
            }

            if (data != null && !data.isEmpty()) {
                stmt.setString(i, data);
                i++;
            }

            if (pais != null && !pais.isEmpty()) {
                stmt.setString(i, pais);
                i++;
            }

            if (avaliacao != null) {
                stmt.setDouble(i, avaliacao);
                i++;
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Cerveja ceva = new Cerveja(
                    rs.getString("nome"),
                    rs.getString("tipo"),
                    rs.getDouble("teorAlcolico"),
                    rs.getInt("ibu"),
                    rs.getString("paisOrigem"),
                    rs.getString("fabricante"),
                    rs.getString("dataDesgustacao"),
                    rs.getString("localDesgustacao"),
                    rs.getDouble("avaliacao"),
                    rs.getString("comentarios")
                );

                ceva.setId(rs.getInt("id"));
                ceva.setIdUsuario(rs.getInt("idUsuario"));

                lista.add(ceva);
            }

            rs.close();
            stmt.close();
           // System.out.print("antes do retorno");
            return lista;

        } catch (SQLException e) {
        	System.out.print(e);
            throw new RuntimeException(e);
        }
    }
    
    public LinkedList<String[]> mediaPorTipo(int idUsuario) {

        String sql = "select tipo, round(avg(avaliacao), 1) as media "
                + "from cerveja where idUsuario = ? "
                + "group by tipo order by media desc";

        LinkedList<String[]> lista = new LinkedList<String[]>();

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setInt(1, idUsuario);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                lista.add(new String[] {
                    rs.getString("tipo"),
                    rs.getString("media")
                });
            }

            rs.close();
            stmt.close();

            return lista;

        } catch (SQLException e) {
        	System.out.print(e);
            throw new RuntimeException(e);
        }
    }
    
    public LinkedList<String[]> rankingFavoritas(int idUsuario) {

        String sql = "select nome, tipo, avaliacao from cerveja "
                + "where idUsuario = ? order by avaliacao desc";

        LinkedList<String[]> lista = new LinkedList<String[]>();

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setInt(1, idUsuario);

            ResultSet rs = stmt.executeQuery();

            int posicao = 1;

            while (rs.next()) {

                lista.add(new String[] {
                    String.valueOf(posicao),
                    rs.getString("nome"),
                    rs.getString("tipo"),
                    rs.getString("avaliacao")
                });

                posicao++;
            }

            rs.close();
            stmt.close();

            return lista;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    public LinkedList<String[]> degustacoesPorMes(int idUsuario, int ano) {

        String sql = "select month(dataDesgustacao) as mes, "
                + "count(*) as quantidade from cerveja "
                + "where idUsuario = ? and year(dataDesgustacao) = ? "
                + "group by month(dataDesgustacao) order by mes";

        LinkedList<String[]> lista = new LinkedList<String[]>();

        try {
            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            stmt.setInt(1, idUsuario);
            stmt.setInt(2, ano);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                lista.add(new String[] {
                    rs.getString("mes"),
                    rs.getString("quantidade")
                });
            }

            rs.close();
            stmt.close();

            return lista;

        } catch (SQLException e) {
        	//System.out.print(e);
        	return null;
            
        }
    }
    
    
    
    
    
    
    
    public LinkedList<Cerveja> listarGaleria(String nome, String tipo) {

        LinkedList<Cerveja> lista = new LinkedList<Cerveja>();

        String sql = "SELECT nome, tipo, teorAlcolico, ibu, "
                   + "paisOrigem, fabricante, "
                   + "ROUND(AVG(avaliacao), 2) AS media, "
                   + "COUNT(*) AS quantidade "
                   + "FROM cerveja WHERE 1=1 ";

        if (!nome.isEmpty()) {
            sql += " AND nome LIKE ?";
        }

        if (!tipo.equals("Todos")) {
            sql += " AND tipo = ?";
        }

        sql += " GROUP BY nome, tipo, teorAlcolico, ibu, "
             + "paisOrigem, fabricante ORDER BY media DESC";

        try {

            PreparedStatement stmt = this.conexao.prepareStatement(sql);

            int i = 1;

            if (!nome.isEmpty()) {
                stmt.setString(i++, "%" + nome + "%");
            }

            if (!tipo.equals("Todos")) {
                stmt.setString(i++, tipo);
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Cerveja c = new Cerveja();

                c.setNome(rs.getString("nome"));
                c.setTipo(rs.getString("tipo"));
                c.setTeorAlcolico(rs.getDouble("teorAlcolico"));
                c.setIbu(rs.getInt("ibu"));
                c.setPaisOrigem(rs.getString("paisOrigem"));
                c.setFabricante(rs.getString("fabricante"));
                c.setAvaliacao(rs.getDouble("media"));
                c.setQuantidadeAvaliacoes(rs.getInt("quantidade"));

                lista.add(c);
            }

            rs.close();
            stmt.close();

            return lista;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
}