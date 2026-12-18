package sn.uasz.SOAP.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.uasz.SOAP.Entite.Personne;

public interface PersonneRepository extends JpaRepository<Personne, Long> {
}
