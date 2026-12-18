package sn.uasz.SOAP.Exception;

import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

// Cette exception est transformée automatiquement en SOAP Fault
@SoapFault(faultCode = FaultCode.CLIENT)
public class PersonneIntrouvableException extends RuntimeException {

    public PersonneIntrouvableException(long id) {
        super("Personne introuvable : " + id);
    }
}
