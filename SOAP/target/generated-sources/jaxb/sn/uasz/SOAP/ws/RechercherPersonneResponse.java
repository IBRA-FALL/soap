//
// Ce fichier a été généré par Eclipse Implementation of JAXB, v4.0.6 
// Voir https://eclipse-ee4j.github.io/jaxb-ri 
// Toute modification apportée à ce fichier sera perdue lors de la recompilation du schéma source. 
//


package sn.uasz.SOAP.ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Classe Java pour anonymous complex type.&lt;/p&gt;
 * 
 * &lt;p&gt;Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.&lt;/p&gt;
 * 
 * &lt;pre&gt;{&#064;code
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="personne" type="{http://uasz.sn/personnes}personneType"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * }&lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "personne"
})
@XmlRootElement(name = "rechercherPersonneResponse")
public class RechercherPersonneResponse {

    @XmlElement(required = true)
    protected PersonneType personne;

    /**
     * Obtient la valeur de la propriété personne.
     * 
     * @return
     *     possible object is
     *     {@link PersonneType }
     *     
     */
    public PersonneType getPersonne() {
        return personne;
    }

    /**
     * Définit la valeur de la propriété personne.
     * 
     * @param value
     *     allowed object is
     *     {@link PersonneType }
     *     
     */
    public void setPersonne(PersonneType value) {
        this.personne = value;
    }

}
