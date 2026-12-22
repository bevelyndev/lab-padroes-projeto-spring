package one.digitalinnovation.gof.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String nome;
	// Novos campos adicionados
	private String email;
    private String telefone;
	private boolean clienteVip;
	private boolean primeiraCompra = true;  
    @ManyToOne
	private Endereco endereco;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	} 

    public Endereco getEndereco() {
		return endereco;
	}

	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}

	// Getters e setters dos novos campos
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public boolean getClienteVip() {
        return clienteVip; 
    }
    public void setClienteVip( boolean clienteVip) {
        this.clienteVip = clienteVip;
    }
    public boolean getPrimeiraCompra() {
        return primeiraCompra; 
    }
    public void setPrimeiraCompra(boolean primeiraCompra) {
        this.primeiraCompra = primeiraCompra;
    }

}
