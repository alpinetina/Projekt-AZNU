package org.vacation.validation;

import org.apache.cxf.Bus;
import org.apache.cxf.bus.spring.SpringBus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.xml.ws.Endpoint;

@Configuration
public class ApplicationConfig {

    @Bean(name = Bus.DEFAULT_BUS_ID)
    public SpringBus springBus() {
        return new SpringBus();
    }

    @Bean
    public ValidationEndpoint validationEndpoint() {
        return new ValidationEndpoint();
    }

    @Bean
    public Endpoint endpoint(Bus bus, ValidationEndpoint validationEndpoint) {
        EndpointImpl endpoint = new EndpointImpl(bus, validationEndpoint);
        endpoint.publish("/service/validation");
        return endpoint;
    }
}