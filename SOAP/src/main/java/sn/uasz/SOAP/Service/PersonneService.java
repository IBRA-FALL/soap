package sn.uasz.SOAP.Service;

import org.springframework.stereotype.Service;
import sn.uasz.SOAP.Entite.Personne;
import sn.uasz.SOAP.Repository.PersonneRepository;

import java.util.List;

@Service
public class PersonneService {

    private final PersonneRepository repository;

    public PersonneService(PersonneRepository repository) {
        this.repository = repository;
    }

    public Personne ajouter(Personne personne) {
        return repository.save(personne);
    }

    public Personne rechercher(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Personne> lister() {
        return repository.findAll();
    }

    public Personne modifier(Long id, Personne donnees) {
        Personne personne = rechercher(id);
        if (personne == null) {
            return null;
        }
        personne.setNom(donnees.getNom());
        personne.setPrenom(donnees.getPrenom());
        personne.setDateNaissance(donnees.getDateNaissance());
        personne.setAdresse(donnees.getAdresse());
        personne.setTelephone(donnees.getTelephone());
        return repository.save(personne);
    }

    public boolean supprimer(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
