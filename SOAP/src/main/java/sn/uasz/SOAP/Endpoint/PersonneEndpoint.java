package sn.uasz.SOAP.Endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import sn.uasz.SOAP.Entite.Personne;
import sn.uasz.SOAP.Exception.PersonneIntrouvableException;
import sn.uasz.SOAP.Service.PersonneService;
import sn.uasz.SOAP.ws.AjouterPersonneRequest;
import sn.uasz.SOAP.ws.AjouterPersonneResponse;
import sn.uasz.SOAP.ws.RechercherPersonneRequest;
import sn.uasz.SOAP.ws.RechercherPersonneResponse;
import sn.uasz.SOAP.ws.ListerPersonnesRequest;
import sn.uasz.SOAP.ws.ListerPersonnesResponse;
import sn.uasz.SOAP.ws.ModifierPersonneRequest;
import sn.uasz.SOAP.ws.ModifierPersonneResponse;
import sn.uasz.SOAP.ws.SupprimerPersonneRequest;
import sn.uasz.SOAP.ws.SupprimerPersonneResponse;
import sn.uasz.SOAP.ws.PersonneType;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;

@Endpoint
public class PersonneEndpoint {

    private static final String NS = "http://uasz.sn/personnes";

    private final PersonneService service;

    public PersonneEndpoint(PersonneService service) {
        this.service = service;
    }

    @PayloadRoot(namespace = NS, localPart = "ajouterPersonneRequest")
    @ResponsePayload
    public AjouterPersonneResponse ajouter(@RequestPayload AjouterPersonneRequest demande) {
        AjouterPersonneResponse reponse = new AjouterPersonneResponse();
        Personne p = creer(demande.getNom(), demande.getPrenom(),
                demande.getDateNaissance(), demande.getAdresse(),
                demande.getTelephone());
        reponse.setId(service.ajouter(p).getId());
        return reponse;
    }

    @PayloadRoot(namespace = NS, localPart = "rechercherPersonneRequest")
    @ResponsePayload
    public RechercherPersonneResponse rechercher(@RequestPayload RechercherPersonneRequest demande) {
        RechercherPersonneResponse reponse = new RechercherPersonneResponse();
        Personne p = service.rechercher(demande.getId());
        if (p == null) {
            throw new PersonneIntrouvableException(demande.getId());
        }
        reponse.setPersonne(convertir(p));
        return reponse;
    }

    @PayloadRoot(namespace = NS, localPart = "listerPersonnesRequest")
    @ResponsePayload
    public ListerPersonnesResponse lister(@RequestPayload ListerPersonnesRequest demande) {
        ListerPersonnesResponse reponse = new ListerPersonnesResponse();
        for (Personne p : service.lister()) {
            reponse.getPersonne().add(convertir(p));
        }
        return reponse;
    }

    @PayloadRoot(namespace = NS, localPart = "modifierPersonneRequest")
    @ResponsePayload
    public ModifierPersonneResponse modifier(@RequestPayload ModifierPersonneRequest demande) {
        ModifierPersonneResponse reponse = new ModifierPersonneResponse();
        Personne donnees = creer(demande.getNom(), demande.getPrenom(),
                demande.getDateNaissance(), demande.getAdresse(),
                demande.getTelephone());
        if (service.modifier(demande.getId(), donnees) == null) {
            throw new PersonneIntrouvableException(demande.getId());
        }
        reponse.setSucces(true);
        return reponse;
    }

    @PayloadRoot(namespace = NS, localPart = "supprimerPersonneRequest")
    @ResponsePayload
    public SupprimerPersonneResponse supprimer(@RequestPayload SupprimerPersonneRequest demande) {
        SupprimerPersonneResponse reponse = new SupprimerPersonneResponse();
        if (!service.supprimer(demande.getId())) {
            throw new PersonneIntrouvableException(demande.getId());
        }
        reponse.setSucces(true);
        return reponse;
    }

    // Données reçues -> entité
    private Personne creer(String nom, String prenom, XMLGregorianCalendar date,
                           String adresse, String telephone) {
        LocalDate dateNaissance = LocalDate.of(
                date.getYear(), date.getMonth(), date.getDay());
        return new Personne(null, nom, prenom, dateNaissance, adresse, telephone);
    }

    // Entité -> type XML généré depuis le XSD
    private PersonneType convertir(Personne p) {
        PersonneType t = new PersonneType();
        t.setId(p.getId());
        t.setNom(p.getNom());
        t.setPrenom(p.getPrenom());
        t.setDateNaissance(DatatypeFactory.newDefaultInstance()
                .newXMLGregorianCalendar(p.getDateNaissance().toString()));
        t.setAdresse(p.getAdresse());
        t.setTelephone(p.getTelephone());
        return t;
    }
}
