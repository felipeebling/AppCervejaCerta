
public class Cerveja {
	private int id;
	private String nome;
	private String tipo;
	private double teorAlcolico;
	private int ibu;
	private String paisOrigem;
	private String fabricante;
	private String dataDesgustacao;
	private String localDesgustacao;
	private double avaliacao;
	private String comentarios;
	private int idUsuario;
	private int quantidadeAvaliacoes;

	public Cerveja() {}
	
	public Cerveja(String nome, String tipo, double teorAlcolico, int ibu, String paisOrigem, String fabricante,
			String dataDesgustacao, String localDesgustacao, double avaliacao, String comentarios) {
		super();
		this.nome = nome;
		this.tipo = tipo;
		this.teorAlcolico = teorAlcolico;
		this.ibu = ibu;
		this.paisOrigem = paisOrigem;
		this.fabricante = fabricante;
		this.dataDesgustacao = dataDesgustacao;
		this.localDesgustacao = localDesgustacao;
		this.avaliacao = avaliacao;
		this.comentarios = comentarios;
	}
	
	
	public int getIdUsuario() {
	    return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
	    this.idUsuario = idUsuario;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public double getTeorAlcolico() {
		return teorAlcolico;
	}
	public void setTeorAlcolico(double teorAlcolico) {
		this.teorAlcolico = teorAlcolico;
	}
	public int getIbu() {
		return ibu;
	}
	public void setIbu(int ibu) {
		this.ibu = ibu;
	}
	public String getPaisOrigem() {
		return paisOrigem;
	}
	public void setPaisOrigem(String paisOrigem) {
		this.paisOrigem = paisOrigem;
	}
	public String getFabricante() {
		return fabricante;
	}
	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
	}
	public String getDataDesgustacao() {
		return dataDesgustacao;
	}
	public void setDataDesgustacao(String dataDesgustacao) {
		this.dataDesgustacao = dataDesgustacao;
	}
	public String getLocalDesgustacao() {
		return localDesgustacao;
	}
	public void setLocalDesgustacao(String localDesgustacao) {
		this.localDesgustacao = localDesgustacao;
	}
	public double getAvaliacao() {
		return avaliacao;
	}
	public void setAvaliacao(double avaliacao) {
		this.avaliacao = avaliacao;
	}
	public String getComentarios() {
		return comentarios;
	}
	public void setComentarios(String comentarios) {
		this.comentarios = comentarios;
	}
	public int getQuantidadeAvaliacoes() {
		return quantidadeAvaliacoes;
	}
	public void setQuantidadeAvaliacoes(int quantidadeAvaliacoes) {
		this.quantidadeAvaliacoes = quantidadeAvaliacoes;
	}
	@Override
	public String toString() {
		return "Cerveja [id=" + id + ", nome=" + nome + ", tipo=" + tipo + ", teorAlcolico=" + teorAlcolico + ", ibu="
				+ ibu + ", paisOrigem=" + paisOrigem + ", fabricante=" + fabricante + ", dataDesgustacao="
				+ dataDesgustacao + ", localDesgustacao=" + localDesgustacao + ", avaliacao=" + avaliacao
				+ ", comentarios=" + comentarios + "]";
	}
	
	
	

}
