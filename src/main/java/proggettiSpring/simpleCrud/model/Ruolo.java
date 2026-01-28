package proggettiSpring.simpleCrud.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name="Ruoli")
public class Ruolo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(length=30,nullable=false,unique=true)
	private String nomeRuolo;
	
	@OneToMany(mappedBy="ruolo",fetch=FetchType.LAZY)/*Seda una parte ci sta un mappedBy allora da un altra parte ci sta obbligatoriamente un oinColumn*/
	private List<Account> accounts;

	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNomeRuolo() {
		return nomeRuolo;
	}

	public void setNomeRuolo(String nomeRuolo) {
		this.nomeRuolo = nomeRuolo;
	}

	
	
	public List<Account> getAccounts() {
		return accounts;
	}

	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}
	
	
	
}
