package atv;

public class Cliente {

	private String cpf;
	private String nome;
	private String email;
	private String endereco;
	
	public String getCPF() {
		return cpf;
	}
	
	public void setCPF(String cpf) {
		this.cpf = cpf;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getEndereco() {
		return endereco;
	}
	
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	
	public String imprimir() {
		return "Cliente:" +
                "\nCPF: " + cpf +
                "\nNome: " + nome +
                "\nE-mail: " + email +
                "\nEndereço: " + endereco;
	}
}
