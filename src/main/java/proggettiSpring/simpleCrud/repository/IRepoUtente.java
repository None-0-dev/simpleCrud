package proggettiSpring.simpleCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import proggettiSpring.simpleCrud.model.Utente;

public interface IRepoUtente extends JpaRepository<Utente, Integer> {
/*questa è l'interfaccia che stiamo dando ad Hibernate e gli stiamo dicendo di implementare tutto
 * quello che gli viene dato
 * 
 * save(T , t) è l'insert o l'update del crud gestito da Hibernate che inserisce un nuovo utente senza argomenti
 * 				e modifica un utente se gli viene dato come Id un argomento.
 * 
 * findAll()
 * 
 * findById(int id)*/
	//public Utente findById(int id);
 /* deleteById(int id)
 * 
 * existsById(int id)*/
}
