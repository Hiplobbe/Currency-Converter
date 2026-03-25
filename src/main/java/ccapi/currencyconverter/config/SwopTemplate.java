package ccapi.currencyconverter.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
public class SwopTemplate extends RestTemplate {

    private final SwopConfig swopConfig;

    public SwopTemplate(SwopConfig swopConfig) {
        this.swopConfig = swopConfig;
    }

    public <T> T getForObject(String url, Class<T>responseType) {
        HttpHeaders headers = new HttpHeaders();

        // Add API key to headers
        if (swopConfig.getKey() != null && !swopConfig.getKey().isEmpty()) {
            headers.set("Authorization", "ApiKey " + swopConfig.getKey());
        }

        HttpEntity<?> entity = new HttpEntity<>(headers);

        try
        {
            ResponseEntity<T> response = this.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    responseType
            );

            return response.getBody();
        }
        catch(Exception ex) {
            log.error("Invalid call to {} || ERROR: {}", url, ex.getMessage());
            return null;
        }
    }
}