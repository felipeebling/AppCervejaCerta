import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;


public class UsuarioDAO {
	private Connection conexao;
	
	public UsuarioDAO() {
		this.conexao = Banco.getConexao();
	}
	
	
public boolean adicionar(Usuario u) {
		String sql = "insert into usuario (nome, email, senha) values (?,?,?)";

		try {
			
			PreparedStatement stmt = this.conexao.prepareStatement(sql);

			
			stmt.setString(1, u.getNome());
			stmt.setString(2, u.getEmail());
			stmt.setString(3, u.getSenha());

			
			stmt.execute();
			stmt.close();
			return true;
		} catch (SQLException e) {
			System.out.print(e);
			return false;
		}
	}
	

public Usuario login(String nome, String senha) {
	
	String sql = "select id,nome,email,senha from usuario where email =? and senha = ?";
	
	try {			
		PreparedStatement stmt = this.conexao.prepareStatement(sql);
		stmt.setString(1,nome);
		stmt.setString(2,senha);
		ResultSet rs = stmt.executeQuery();
		
		if(rs != null && rs.next()){
			
			Usuario u = new Usuario(rs.getString("nome"), rs.getString("email"), rs.getString("senha"));
			u.setId(rs.getInt("id"));
			
			rs.close();
			stmt.close();
			return u;
			
		}else {
			return null;	
		}
					
	} catch (SQLException e) {
		throw new RuntimeException(e);
	}
}



	
}
