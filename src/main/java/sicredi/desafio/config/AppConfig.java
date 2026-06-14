package sicredi.desafio.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.Properties;

@Configuration
@EnableRetry
public class AppConfig {

    @Bean(name = "sqlQueries")
    public Properties sqlQueries() throws IOException {
        Properties props = new Properties();
        props.loadFromXML(getClass().getResourceAsStream("/xml/sql-queries.xml"));
        return props;
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
