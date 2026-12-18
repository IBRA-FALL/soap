package sn.uasz.SOAP.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.WsConfigurer;
import org.springframework.ws.server.EndpointInterceptor;
import org.springframework.ws.soap.server.endpoint.interceptor.PayloadValidatingInterceptor;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

import java.util.List;

@Configuration
public class WebServiceConfig implements WsConfigurer {

    @Bean
    public XsdSchema schemaPersonnes() {
        return new SimpleXsdSchema(new ClassPathResource("personnes.xsd"));
    }

    // WSDL publié sur http://localhost:8083/ws/personnes.wsdl
    @Bean(name = "personnes")
    public DefaultWsdl11Definition wsdl(XsdSchema schemaPersonnes) {
        DefaultWsdl11Definition definition = new DefaultWsdl11Definition();
        definition.setPortTypeName("PersonnesPort");
        definition.setLocationUri("/ws");
        definition.setTargetNamespace("http://uasz.sn/personnes");
        definition.setSchema(schemaPersonnes);
        return definition;
    }

    // Vérifie que chaque requête respecte le XSD
    @Bean
    public PayloadValidatingInterceptor validation() {
        PayloadValidatingInterceptor interceptor = new PayloadValidatingInterceptor();
        interceptor.setSchema(new ClassPathResource("personnes.xsd"));
        interceptor.setValidateRequest(true);
        return interceptor;
    }

    @Override
    public void addInterceptors(List<EndpointInterceptor> interceptors) {
        interceptors.add(validation());
    }
}
