//
// Ce fichier a été généré par Eclipse Implementation of JAXB, v4.0.6 
// Voir https://eclipse-ee4j.github.io/jaxb-ri 
// Toute modification apportée à ce fichier sera perdue lors de la recompilation du schéma source. 
//


package sn.uasz.SOAP.ws;

import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the sn.uasz.SOAP.ws package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: sn.uasz.SOAP.ws
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AjouterPersonneRequest }
     * 
     * @return
     *     the new instance of {@link AjouterPersonneRequest }
     */
    public AjouterPersonneRequest createAjouterPersonneRequest() {
        return new AjouterPersonneRequest();
    }

    /**
     * Create an instance of {@link AjouterPersonneResponse }
     * 
     * @return
     *     the new instance of {@link AjouterPersonneResponse }
     */
    public AjouterPersonneResponse createAjouterPersonneResponse() {
        return new AjouterPersonneResponse();
    }

    /**
     * Create an instance of {@link RechercherPersonneRequest }
     * 
     * @return
     *     the new instance of {@link RechercherPersonneRequest }
     */
    public RechercherPersonneRequest createRechercherPersonneRequest() {
        return new RechercherPersonneRequest();
    }

    /**
     * Create an instance of {@link RechercherPersonneResponse }
     * 
     * @return
     *     the new instance of {@link RechercherPersonneResponse }
     */
    public RechercherPersonneResponse createRechercherPersonneResponse() {
        return new RechercherPersonneResponse();
    }

    /**
     * Create an instance of {@link PersonneType }
     * 
     * @return
     *     the new instance of {@link PersonneType }
     */
    public PersonneType createPersonneType() {
        return new PersonneType();
    }

    /**
     * Create an instance of {@link ListerPersonnesRequest }
     * 
     * @return
     *     the new instance of {@link ListerPersonnesRequest }
     */
    public ListerPersonnesRequest createListerPersonnesRequest() {
        return new ListerPersonnesRequest();
    }

    /**
     * Create an instance of {@link ListerPersonnesResponse }
     * 
     * @return
     *     the new instance of {@link ListerPersonnesResponse }
     */
    public ListerPersonnesResponse createListerPersonnesResponse() {
        return new ListerPersonnesResponse();
    }

    /**
     * Create an instance of {@link ModifierPersonneRequest }
     * 
     * @return
     *     the new instance of {@link ModifierPersonneRequest }
     */
    public ModifierPersonneRequest createModifierPersonneRequest() {
        return new ModifierPersonneRequest();
    }

    /**
     * Create an instance of {@link ModifierPersonneResponse }
     * 
     * @return
     *     the new instance of {@link ModifierPersonneResponse }
     */
    public ModifierPersonneResponse createModifierPersonneResponse() {
        return new ModifierPersonneResponse();
    }

    /**
     * Create an instance of {@link SupprimerPersonneRequest }
     * 
     * @return
     *     the new instance of {@link SupprimerPersonneRequest }
     */
    public SupprimerPersonneRequest createSupprimerPersonneRequest() {
        return new SupprimerPersonneRequest();
    }

    /**
     * Create an instance of {@link SupprimerPersonneResponse }
     * 
     * @return
     *     the new instance of {@link SupprimerPersonneResponse }
     */
    public SupprimerPersonneResponse createSupprimerPersonneResponse() {
        return new SupprimerPersonneResponse();
    }

}
