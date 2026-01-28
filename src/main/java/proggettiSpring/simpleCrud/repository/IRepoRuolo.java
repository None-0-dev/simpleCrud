package proggettiSpring.simpleCrud.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.*;

import proggettiSpring.simpleCrud.model.Ruolo;

@Repository
public interface IRepoRuolo extends JpaRepository<Ruolo, Integer>{

}