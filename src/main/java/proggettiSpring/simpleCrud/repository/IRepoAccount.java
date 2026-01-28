package proggettiSpring.simpleCrud.repository;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.*;

import proggettiSpring.simpleCrud.model.*;

@Repository
public interface IRepoAccount extends JpaRepository<Account, Integer>{

}