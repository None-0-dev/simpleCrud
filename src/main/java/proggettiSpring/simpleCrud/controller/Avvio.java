package proggettiSpring.simpleCrud.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import proggettiSpring.simpleCrud.model.Utente;
import proggettiSpring.simpleCrud.repository.IRepoUtente;


/*gestisco una */

/*Qui puoi specificare se stai lavorando in un programma Monolitico
 *  con architettura 3-tiers con @Controller
 *  
 * mentre con @RestController invece è per un programma costituito
 *  da MicroServizi con architettura n-tiers*/

@RestController
public class Avvio {
	@Autowired
	IRepoUtente iru; /*è la variabile dove viene memorizzata una variabile Iniettata*/

	/*il \ si mette prima di saluto per specificare che il metodo saluto ha un percorso ben definito*/
	@GetMapping("/saluto")
	public String saluto(){
		return "CIAO";
	}
	
	@GetMapping("/saluto2")
	public String saluto(@RequestParam String parte1, String parte2){
		return parte1 + " " + parte2;
	}
	
	@GetMapping("/upsert")
	public String upsert(Utente utente) {
		iru.save(utente);
		return "Inserimento avvenuto con Successo";
	}
	
	@GetMapping("/readAll")
	public List<Utente> readAll(Utente utente) {
		return iru.findAll();
	}
	
	@GetMapping("/readOne")
	public Optional<Utente> readOne(@RequestParam int id) {
		return iru.findById(id);
	}
	
	@GetMapping("/remove")
	public  String remove(@RequestParam int id) {
		iru.deleteById(id);
		return "Rimozione Avvenuta con successo";
	}
	
	/*aggiungi 2 nuove classi model che hanno:
	 * 	Ruolo: id , nomeRuolo
	 * 	Account: id ,username unique,password not null,email unique
	 * 		Mappate con @JPA
	 * 		Perchè Hibernate e JPA sono correlate
	 * 
	 * 2 Interfacce CRUD:
	 * 		
	 * 		*/
}
